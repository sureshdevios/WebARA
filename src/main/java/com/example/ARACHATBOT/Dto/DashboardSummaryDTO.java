package com.example.ARACHATBOT.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummaryDTO {

    private long totalIssues;
    private long resolvedIssues;
    private long inProgressIssues;
    private long unresolvedIssues;
}