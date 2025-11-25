package com.anu.cpcompendiumapi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "problems")
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- NEW: Link to User ---
    @Column(nullable = false)
    private Long userId;

    private String name;
    private String url;
    private String source;
    private String difficulty;

    @Column(nullable = true)
    private Integer rating;

    @Lob
    @Column(nullable = true, columnDefinition="TEXT")
    private String remarks;

    @Column(nullable = true)
    private String submissionLink;

    private Instant addedAt;
    private int revisionLevel;

    @Column(nullable = true)
    private LocalDate nextRevisionDate;
}