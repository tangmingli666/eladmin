package me.zhengjie.modules.analytics.repository;

import me.zhengjie.modules.analytics.domain.VisitStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @author /
 */
public interface VisitStatsRepository extends JpaRepository<VisitStats, Long>, JpaSpecificationExecutor<VisitStats> {

    /**
     * 按日期统计访问量
     */
    @Query(value = "SELECT DATE(visit_date) AS date, COUNT(*) AS count FROM analytics_visit_stats WHERE visit_date BETWEEN :startDate AND :endDate GROUP BY DATE(visit_date) ORDER BY date", nativeQuery = true)
    List<Map<String, Object>> countByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 按页面统计访问量
     */
    @Query(value = "SELECT page, COUNT(*) AS count FROM analytics_visit_stats WHERE visit_date BETWEEN :startDate AND :endDate GROUP BY page ORDER BY count DESC", nativeQuery = true)
    List<Map<String, Object>> countByPage(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 统计总访问量
     */
    long countByVisitDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}
