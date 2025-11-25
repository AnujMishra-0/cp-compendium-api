package com.anu.cpcompendiumapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "quick_links")
public class QuickLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- NEW: Link to User ---
    @Column(nullable = false)
    private Long userId;

    private String name;
    private String url;

    @Lob
    @Column(nullable = true, columnDefinition="TEXT")
    private String logoSvg;
}