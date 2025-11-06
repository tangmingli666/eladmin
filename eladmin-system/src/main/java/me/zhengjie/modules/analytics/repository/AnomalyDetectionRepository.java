package me.zhengjie.modules.analytics.repository;

import me.zhengjie.modules.analytics.domain.AnomalyDetection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @author /
 */
public interface AnomalyDetectionRepository extends JpaRepository<AnomalyDetection, Long>, JpaSpecificationExecutor<AnomalyDetection> {
}
