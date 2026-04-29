package com.example.ARACHATBOT.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryIssueDTO {

    private String country;
    private long totalIssues;
}
