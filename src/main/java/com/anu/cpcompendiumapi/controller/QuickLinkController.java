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
public class QuickLinkController {

    @Autowired
    private QuickLinkService quickLinkService;

    @GetMapping
    public List<QuickLink> getAllLinks(@RequestHeader("X-User-Id") Long userId) {
        return quickLinkService.getAllLinks(userId);
    }

    @PostMapping
    public ResponseEntity<QuickLink> createLink(@RequestHeader("X-User-Id") Long userId, @RequestBody QuickLinkRequestDTO dto) {
        QuickLink newLink = quickLinkService.createLink(userId, dto);
        return new ResponseEntity<>(newLink, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLink(@PathVariable Long id) {
        quickLinkService.deleteLink(id);
        return ResponseEntity.noContent().build();
    }
}