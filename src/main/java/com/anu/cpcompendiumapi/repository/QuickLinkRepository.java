package com.anu.cpcompendiumapi.repository;

import com.anu.cpcompendiumapi.entity.QuickLink;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuickLinkRepository extends JpaRepository<QuickLink, Long> {
    List<QuickLink> findByUserId(Long userId);
}
