package com.example.ARACHATBOT.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "rms_report_details")
public class RMSReportDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "report_name")
    private String reportName;

    @Column(name = "report_type")
    private String reportType;

    @Column(name = "sub_group_name")
    private String subGroupName;

    @Column(name = "sub_group_type")
    private String subGroupType;

    @Column(name = "group_name")
    private String groupName;

    @Column(name = "group_type")
    private String groupType;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "group_id")
    private String groupId;

    @Column(name = "sub_group_id")
    private String subGroupId;

    // ⚠️ Remove if not required (duplicate/confusing)
    // @Column(name = "id")
    // private String id;

    @Column(name = "group_icon")
    private String groupIcon;

    @Column(name = "sub_group_icon")
    private String subGroupIcon;

    @Column(name = "report_icon")
    private String reportIcon;

    @Column(name = "url")
    private String url;

    @Column(name = "order_id")
    private String orderId;
}