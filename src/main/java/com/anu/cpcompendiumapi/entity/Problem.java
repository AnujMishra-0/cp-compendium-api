package com.anu.cpcompendiumapi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;
import java.time.LocalDate;

@Data // Lombok: auto-generates getters, setters, toString, etc.
@Entity
@Table(name = "problems")
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String url;
    private String source;
    private String difficulty;

    @Column(nullable = true)
    private Integer rating;

    @Lob // Large Object, for longer text
    @Column(nullable = true, columnDefinition="TEXT")
    private String remarks;

    @Column(nullable = true)
    private String submissionLink;

    // We will set this in the service layer
    private Instant addedAt;

    private int revisionLevel;

    @Column(nullable = true)
    private LocalDate nextRevisionDate;
}
