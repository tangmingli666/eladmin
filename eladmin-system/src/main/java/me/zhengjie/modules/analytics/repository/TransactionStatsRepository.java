package me.zhengjie.modules.analytics.repository;

import me.zhengjie.modules.analytics.domain.TransactionStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * @author /
 */
public interface TransactionStatsRepository extends JpaRepository<TransactionStats, Long>, JpaSpecificationExecutor<TransactionStats> {

    /**
     * 按日期统计交易额
     */
    @Query(value = "SELECT DATE(transaction_date) AS date, SUM(amount) AS totalAmount, COUNT(*) AS count FROM analytics_transaction_stats WHERE transaction_date BETWEEN :startDate AND :endDate GROUP BY DATE(transaction_date) ORDER BY date", nativeQuery = true)
    List<Map<String, Object>> sumByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 按交易类型统计
     */
    @Query(value = "SELECT type, SUM(amount) AS totalAmount, COUNT(*) AS count FROM analytics_transaction_stats WHERE transaction_date BETWEEN :startDate AND :endDate GROUP BY type ORDER BY totalAmount DESC", nativeQuery = true)
    List<Map<String, Object>> sumByType(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 统计总交易额
     */
    @Query(value = "SELECT SUM(amount) FROM analytics_transaction_stats WHERE transaction_date BETWEEN :startDate AND :endDate", nativeQuery = true)
    BigDecimal sumAmountByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * 统计交易笔数
     */
    long countByTransactionDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}
