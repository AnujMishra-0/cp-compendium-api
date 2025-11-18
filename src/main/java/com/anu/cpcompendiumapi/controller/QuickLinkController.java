package com.anu.cpcompendiumapi.controller;

import com.anu.cpcompendiumapi.dto.QuickLinkRequestDTO;
import com.anu.cpcompendiumapi.entity.QuickLink;
import com.anu.cpcompendiumapi.service.QuickLinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/links")
// We use the global WebConfig (WebConfig.java) for CORS,
// so we don't need the @CrossOrigin annotation here.
public class QuickLinkController {

    @Autowired
    private QuickLinkService quickLinkService;

    /**
     * GET /api/links
     * Fetches all quick links.
     * Mapped to API Doc 2.1
     */
    @GetMapping
    public List<QuickLink> getAllLinks() {
        return quickLinkService.getAllLinks();
    }

    /**
     * POST /api/links
     * Creates a new quick link from a DTO.
     * Mapped to API Doc 2.2
     */
    @PostMapping
    public ResponseEntity<QuickLink> createLink(@RequestBody QuickLinkRequestDTO dto) {
        QuickLink newLink = quickLinkService.createLink(dto);
        // Return 201 Created status with the new link in the body
        return new ResponseEntity<>(newLink, HttpStatus.CREATED);
    }

    /**
     * DELETE /api/links/{id}
     * Deletes a quick link by its ID.
     * Mapped to API Doc 2.3
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLink(@PathVariable Long id) {
        quickLinkService.deleteLink(id);
        // Return 204 No Content status
        return ResponseEntity.noContent().build();
    }
}