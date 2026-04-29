package com.example.ARACHATBOT.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceWiseDTO {

    private String service;
    private long totalIssues;
    private long resolvedIssues;
    private double percentage;
}
