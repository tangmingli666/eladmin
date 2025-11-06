package me.zhengjie.modules.analytics.rest;

import me.zhengjie.aop.log.Log;
import me.zhengjie.modules.analytics.domain.AnomalyDetection;
import me.zhengjie.modules.analytics.domain.OperationReport;
import me.zhengjie.modules.analytics.domain.TransactionStats;
import me.zhengjie.modules.analytics.domain.VisitStats;
import me.zhengjie.modules.analytics.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 智能运营分析控制器
 * @author /
 */
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @Log("保存访问统计")
    @PostMapping("/visit")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Void> saveVisitStats(@RequestBody VisitStats visitStats) {
        analyticsService.saveVisitStats(visitStats);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Log("保存交易统计")
    @PostMapping("/transaction")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Void> saveTransactionStats(@RequestBody TransactionStats transactionStats) {
        analyticsService.saveTransactionStats(transactionStats);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Log("获取访问统计")
    @GetMapping("/visit")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getVisitStats(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return new ResponseEntity<>(analyticsService.getVisitStats(startDate, endDate), HttpStatus.OK);
    }

    @Log("获取交易统计")
    @GetMapping("/transaction")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getTransactionStats(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return new ResponseEntity<>(analyticsService.getTransactionStats(startDate, endDate), HttpStatus.OK);
    }

    @Log("检测异常数据")
    @GetMapping("/anomalies")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<AnomalyDetection>> detectAnomalies(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return new ResponseEntity<>(analyticsService.detectAnomalies(startDate, endDate), HttpStatus.OK);
    }

    @Log("生成运营报告")
    @PostMapping("/report")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<OperationReport> generateReport(
            @RequestParam("type") String type,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return new ResponseEntity<>(analyticsService.generateReport(type, startDate, endDate), HttpStatus.OK);
    }

    @Log("预测策略效果")
    @PostMapping("/predict")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> predictStrategyEffect(@RequestBody Map<String, Object> params) {
        return new ResponseEntity<>(analyticsService.predictStrategyEffect(params), HttpStatus.OK);
    }
}
