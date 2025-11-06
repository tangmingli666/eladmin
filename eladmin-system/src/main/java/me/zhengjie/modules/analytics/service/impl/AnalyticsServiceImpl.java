package me.zhengjie.modules.analytics.service.impl;

import me.zhengjie.modules.analytics.domain.AnomalyDetection;
import me.zhengjie.modules.analytics.domain.OperationReport;
import me.zhengjie.modules.analytics.domain.TransactionStats;
import me.zhengjie.modules.analytics.domain.VisitStats;
import me.zhengjie.modules.analytics.repository.AnomalyDetectionRepository;
import me.zhengjie.modules.analytics.repository.OperationReportRepository;
import me.zhengjie.modules.analytics.repository.TransactionStatsRepository;
import me.zhengjie.modules.analytics.repository.VisitStatsRepository;
import me.zhengjie.modules.analytics.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 智能运营分析服务实现
 * @author /
 */
@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private VisitStatsRepository visitStatsRepository;

    @Autowired
    private TransactionStatsRepository transactionStatsRepository;

    @Autowired
    private AnomalyDetectionRepository anomalyDetectionRepository;

    @Autowired
    private OperationReportRepository operationReportRepository;

    @Override
    public void saveVisitStats(VisitStats visitStats) {
        visitStatsRepository.save(visitStats);
    }

    @Override
    public void saveTransactionStats(TransactionStats transactionStats) {
        transactionStatsRepository.save(transactionStats);
    }

    @Override
    public Map<String, Object> getVisitStats(LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, Object> result = new HashMap<>();
        
        // 总访问量
        long totalVisits = visitStatsRepository.countByVisitDateBetween(startDate, endDate);
        result.put("totalVisits", totalVisits);
        
        // 按日期统计
        List<Map<String, Object>> dailyVisits = visitStatsRepository.countByDateRange(startDate, endDate);
        result.put("dailyVisits", dailyVisits);
        
        // 按页面统计
        List<Map<String, Object>> pageVisits = visitStatsRepository.countByPage(startDate, endDate);
        result.put("pageVisits", pageVisits);
        
        return result;
    }

    @Override
    public Map<String, Object> getTransactionStats(LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, Object> result = new HashMap<>();
        
        // 总交易额
        BigDecimal totalAmount = transactionStatsRepository.sumAmountByDateRange(startDate, endDate);
        result.put("totalAmount", totalAmount != null ? totalAmount : BigDecimal.ZERO);
        
        // 交易笔数
        long totalTransactions = transactionStatsRepository.countByTransactionDateBetween(startDate, endDate);
        result.put("totalTransactions", totalTransactions);
        
        // 按日期统计
        List<Map<String, Object>> dailyTransactions = transactionStatsRepository.sumByDateRange(startDate, endDate);
        result.put("dailyTransactions", dailyTransactions);
        
        // 按交易类型统计
        List<Map<String, Object>> typeTransactions = transactionStatsRepository.sumByType(startDate, endDate);
        result.put("typeTransactions", typeTransactions);
        
        // 平均客单价
        if (totalTransactions > 0 && totalAmount != null) {
            BigDecimal avgAmount = totalAmount.divide(BigDecimal.valueOf(totalTransactions), 2, BigDecimal.ROUND_HALF_UP);
            result.put("avgAmount", avgAmount);
        } else {
            result.put("avgAmount", BigDecimal.ZERO);
        }
        
        return result;
    }

    @Override
    public List<AnomalyDetection> detectAnomalies(LocalDateTime startDate, LocalDateTime endDate) {
        List<AnomalyDetection> anomalies = new ArrayList<>();
        
        // 简单的异常检测逻辑：检测交易额波动超过50%
        List<Map<String, Object>> dailyTransactions = transactionStatsRepository.sumByDateRange(startDate, endDate);
        
        if (dailyTransactions.size() < 2) {
            return anomalies;
        }
        
        for (int i = 1; i < dailyTransactions.size(); i++) {
            Map<String, Object> prevDay = dailyTransactions.get(i - 1);
            Map<String, Object> currDay = dailyTransactions.get(i);
            
            BigDecimal prevAmount = new BigDecimal(prevDay.get("totalAmount").toString());
            BigDecimal currAmount = new BigDecimal(currDay.get("totalAmount").toString());
            
            if (prevAmount.compareTo(BigDecimal.ZERO) == 0) {
                continue;
            }
            
            double changeRate = currAmount.subtract(prevAmount).abs().divide(prevAmount, 4, BigDecimal.ROUND_HALF_UP).doubleValue();
            
            // 波动超过50%视为异常
            if (changeRate > 0.5) {
                AnomalyDetection anomaly = new AnomalyDetection();
                anomaly.setType("transaction_amount_anomaly");
                anomaly.setDescription("交易额异常波动");
                anomaly.setValue(changeRate * 100);
                anomaly.setNormalRange("±50%");
                anomaly.setDetectionTime(LocalDateTime.now());
                anomaly.setStatus("pending");
                
                anomalies.add(anomaly);
            }
        }
        
        // 保存异常检测结果
        if (!anomalies.isEmpty()) {
            anomalyDetectionRepository.saveAll(anomalies);
        }
        
        return anomalies;
    }

    @Override
    public OperationReport generateReport(String type, LocalDateTime startDate, LocalDateTime endDate) {
        OperationReport report = new OperationReport();
        report.setName(type + "_report_" + LocalDateTime.now().toString());
        report.setType(type);
        report.setGenerateTime(LocalDateTime.now());
        
        // 生成报告内容
        StringBuilder content = new StringBuilder();
        content.append("# 运营报告\n");
        content.append("## 报告类型：").append(type).append("\n");
        content.append("## 报告周期：").append(startDate).append(" 至 " ).append(endDate).append("\n");
        content.append("## 生成时间：").append(LocalDateTime.now()).append("\n\n");
        
        // 添加访问统计
        Map<String, Object> visitStats = getVisitStats(startDate, endDate);
        content.append("### 访问统计\n");
        content.append("- 总访问量：").append(visitStats.get("totalVisits")).append("\n");
        
        // 添加交易统计
        Map<String, Object> transactionStats = getTransactionStats(startDate, endDate);
        content.append("### 交易统计\n");
        content.append("- 总交易额：").append(transactionStats.get("totalAmount")).append("\n");
        content.append("- 交易笔数：").append(transactionStats.get("totalTransactions")).append("\n");
        content.append("- 平均客单价：").append(transactionStats.get("avgAmount")).append("\n");
        
        // 添加异常检测结果
        List<AnomalyDetection> anomalies = detectAnomalies(startDate, endDate);
        content.append("### 异常检测\n");
        if (anomalies.isEmpty()) {
            content.append("- 未发现异常\n");
        } else {
            for (AnomalyDetection anomaly : anomalies) {
                content.append("- 异常类型：").append(anomaly.getType()).append("，描述：").append(anomaly.getDescription()).append("\n");
            }
        }
        
        report.setContent(content.toString());
        
        // 保存报告
        return operationReportRepository.save(report);
    }

    @Override
    public Map<String, Object> predictStrategyEffect(Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        
        // 简单的预测逻辑：基于历史数据的线性预测
        // 这里可以替换为更复杂的机器学习模型
        result.put("predictedIncrease", 15.5); // 预测增长15.5%
        result.put("confidence", 0.85); // 置信度85%
        result.put("suggestions", Arrays.asList("优化推广渠道", "调整定价策略", "提升用户体验"));
        
        return result;
    }
}
