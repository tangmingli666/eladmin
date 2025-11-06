package me.zhengjie.modules.analytics.domain;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 运营报告
 * @author /
 */
@Data
@Entity
@Table(name = "analytics_operation_report")
public class OperationReport implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 报告名称
     */
    private String name;

    /**
     * 报告类型
     */
    private String type;

    /**
     * 报告内容
     */
    @Lob
    private String content;

    /**
     * 生成时间
     */
    private LocalDateTime generateTime;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time")
    private LocalDateTime createTime;
}
