package me.zhengjie.modules.analytics.repository;

import me.zhengjie.modules.analytics.domain.OperationReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * @author /
 */
public interface OperationReportRepository extends JpaRepository<OperationReport, Long>, JpaSpecificationExecutor<OperationReport> {
}
