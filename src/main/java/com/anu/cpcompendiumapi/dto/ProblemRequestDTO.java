package com.anu.cpcompendiumapi.dto;

import lombok.Data;

@Data
public class ProblemRequestDTO {
    private String name;
    private String url;
    private String source;
    private String difficulty;
    private Integer rating;
    private String remarks;
    private String submissionLink;
    
    // --- NEW FIELDS ---
    private String editorialUrl;
    private String imageUrl;
    private boolean skipRevision;
}