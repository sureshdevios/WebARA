package com.example.ARACHATBOT.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "customer_issues")
@Data
public class CustomerIssueStatusEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sno")
	private int id;

	@Column(name = "msisdn")
	private String msisdn;

	@Column(name = "issue_type")
	private String issueType;

	@Column(name = "issue_status")
	private String issueStatus;

	@Column(name = "date")
	private LocalDateTime  date;

	@Column(name = "country")
	private String country;
	
	@Column(name = "operator")
	private String operator;

	@Column(name = "service")
	private String service;

	@Column(name = "imsi")
	private String imsi;

	@Column(name = "service_status")
	private String serviceStatus;
}
