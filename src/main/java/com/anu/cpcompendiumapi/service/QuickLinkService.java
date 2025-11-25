package com.anu.cpcompendiumapi.service;

import com.anu.cpcompendiumapi.dto.QuickLinkRequestDTO;
import com.anu.cpcompendiumapi.entity.QuickLink;
import com.anu.cpcompendiumapi.repository.QuickLinkRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuickLinkService {

    @Autowired
    private QuickLinkRepository quickLinkRepository;

    public List<QuickLink> getAllLinks(Long userId) {
        return quickLinkRepository.findByUserId(userId);
    }

    public QuickLink createLink(Long userId, QuickLinkRequestDTO dto) {
        QuickLink link = new QuickLink();
        link.setUserId(userId);
        link.setName(dto.getName());
        link.setUrl(dto.getUrl());
        link.setLogoSvg(dto.getLogoSvg());
        return quickLinkRepository.save(link);
    }

    public void deleteLink(Long id) {
        if (!quickLinkRepository.existsById(id)) {
            throw new EntityNotFoundException("QuickLink not found with id: " + id);
        }
        quickLinkRepository.deleteById(id);
    }
}