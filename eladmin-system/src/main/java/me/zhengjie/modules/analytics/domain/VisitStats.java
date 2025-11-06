package me.zhengjie.modules.analytics.domain;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 访问统计
 * @author /
 */
@Data
@Entity
@Table(name = "analytics_visit_stats")
public class VisitStats implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 访问日期
     */
    private LocalDateTime visitDate;

    /**
     * 访问IP
     */
    private String ip;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 访问页面
     */
    private String page;

    /**
     * 停留时间(秒)
     */
    private Integer stayTime;

    /**
     * 设备类型
     */
    private String deviceType;

    /**
     * 浏览器
     */
    private String browser;

    /**
     * 操作系统
     */
    private String os;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time")
    private LocalDateTime createTime;
}
