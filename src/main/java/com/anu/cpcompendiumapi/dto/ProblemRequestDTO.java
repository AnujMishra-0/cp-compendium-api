package com.anu.cpcompendiumapi.dto;

import lombok.Data;

// This DTO matches the fields the user sends when *creating* a problem
@Data
public class ProblemRequestDTO {
    private String name;
    private String url;
    private String source;
    private String difficulty;
    private Integer rating;
    private String remarks;
    private String submissionLink;
}