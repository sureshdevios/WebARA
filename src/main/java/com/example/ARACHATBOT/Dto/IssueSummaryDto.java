package com.example.ARACHATBOT.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueSummaryDto {

	private String month;           
    private long totalIssues;
    private long resolvedIssues;
    private long unresolvedIssues;
    private double resolvedPercentage;
	
}
