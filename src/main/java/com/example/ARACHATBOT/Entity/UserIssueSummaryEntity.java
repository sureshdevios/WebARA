package com.example.ARACHATBOT.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "summary_customer_issues")
public class UserIssueSummaryEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	@Column(name = "TotalIssues")
	private Integer totalIssues;

	@Column(name = "ResolvedIssues")
	private Integer resolvedIssues;

	@Column(name = "InProgressIssues")
	private Integer inProgressIssues;

	@Column(name = "UnresolvedIssues")
	private Integer unresolvedIssues;

}
