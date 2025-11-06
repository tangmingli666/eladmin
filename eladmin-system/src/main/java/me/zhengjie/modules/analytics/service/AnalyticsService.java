package me.zhengjie.modules.analytics.service;

import me.zhengjie.modules.analytics.domain.AnomalyDetection;
import me.zhengjie.modules.analytics.domain.OperationReport;
import me.zhengjie.modules.analytics.domain.TransactionStats;
import me.zhengjie.modules.analytics.domain.VisitStats;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 智能运营分析服务
 * @author /
 */
public interface AnalyticsService {

    /**
     * 保存访问统计
     */
    void saveVisitStats(VisitStats visitStats);

    /**
     * 保存交易统计
     */
    void saveTransactionStats(TransactionStats transactionStats);

    /**
     * 获取访问统计数据
     */
    Map<String, Object> getVisitStats(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 获取交易统计数据
     */
    Map<String, Object> getTransactionStats(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 检测异常数据
     */
    List<AnomalyDetection> detectAnomalies(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 生成运营报告
     */
    OperationReport generateReport(String type, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * 预测策略效果
     */
    Map<String, Object> predictStrategyEffect(Map<String, Object> params);
}
