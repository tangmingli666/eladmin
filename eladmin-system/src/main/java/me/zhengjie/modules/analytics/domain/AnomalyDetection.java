package me.zhengjie.modules.analytics.domain;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 异常检测
 * @author /
 */
@Data
@Entity
@Table(name = "analytics_anomaly_detection")
public class AnomalyDetection implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 异常类型
     */
    private String type;

    /**
     * 异常描述
     */
    private String description;

    /**
     * 异常值
     */
    private Double value;

    /**
     * 正常范围
     */
    private String normalRange;

    /**
     * 检测时间
     */
    private LocalDateTime detectionTime;

    /**
     * 状态
     */
    private String status;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time")
    private LocalDateTime createTime;
}
