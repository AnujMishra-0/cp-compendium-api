package com.anu.cpcompendiumapi.service;

import com.anu.cpcompendiumapi.dto.ProblemRequestDTO;
import com.anu.cpcompendiumapi.entity.Problem;
import com.anu.cpcompendiumapi.repository.ProblemRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemService {

    @Autowired
    private ProblemRepository problemRepository;

    private static final int[] SR_INTERVALS_DAYS = {2, 3, 5, 7, 11, 20, 30};

    public List<Problem> getAllProblems(Long userId) {
        return problemRepository.findByUserId(userId);
    }

    public Problem createProblem(Long userId, ProblemRequestDTO dto) {
        Problem problem = mapDtoToNewProblem(dto);
        problem.setUserId(userId);
        return problemRepository.save(problem);
    }

    public List<Problem> batchCreateProblems(Long userId, List<ProblemRequestDTO> dtos) {
        List<Problem> newProblems = dtos.stream()
                .map(dto -> {
                    Problem p = mapDtoToNewProblem(dto);
                    p.setUserId(userId);
                    return p;
                })
                .collect(Collectors.toList());
        return problemRepository.saveAll(newProblems);
    }

    public Problem updateProblem(Long id, Problem problemDetails) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Problem not found with id: " + id));

        problem.setName(problemDetails.getName());
        problem.setUrl(problemDetails.getUrl());
        problem.setSource(problemDetails.getSource());
        problem.setDifficulty(problemDetails.getDifficulty());
        problem.setRating(problemDetails.getRating());
        problem.setRemarks(problemDetails.getRemarks());
        problem.setSubmissionLink(problemDetails.getSubmissionLink());
        
        // --- UPDATED FOR NEW FIELDS ---
        problem.setEditorialUrl(problemDetails.getEditorialUrl());
        problem.setImageUrl(problemDetails.getImageUrl());
        problem.setSkipRevision(problemDetails.isSkipRevision());
        
        problem.setRevisionLevel(problemDetails.getRevisionLevel());
        
        // Logic check: if skipRevision is toggled during an update
        if (problemDetails.isSkipRevision()) {
            problem.setNextRevisionDate(null);
        } else {
            problem.setNextRevisionDate(problemDetails.getNextRevisionDate());
        }

        return problemRepository.save(problem);
    }

    public void deleteProblem(Long id) {
        if (!problemRepository.existsById(id)) {
            throw new EntityNotFoundException("Problem not found with id: " + id);
        }
        problemRepository.deleteById(id);
    }

    private Problem mapDtoToNewProblem(ProblemRequestDTO dto) {
        Problem problem = new Problem();
        problem.setName(dto.getName());
        problem.setUrl(dto.getUrl());
        problem.setSource(dto.getSource());
        problem.setDifficulty(dto.getDifficulty());
        problem.setRating(dto.getRating());
        problem.setRemarks(dto.getRemarks());
        problem.setSubmissionLink(dto.getSubmissionLink());
        
        // --- NEW FIELDS ---
        problem.setEditorialUrl(dto.getEditorialUrl());
        problem.setImageUrl(dto.getImageUrl());
        problem.setSkipRevision(dto.isSkipRevision());
        
        problem.setAddedAt(Instant.now());
        problem.setRevisionLevel(0);
        
        // --- SRS LOGIC UPDATE ---
        if (dto.isSkipRevision()) {
            problem.setNextRevisionDate(null);
        } else {
            problem.setNextRevisionDate(getNextRevisionDate(0, LocalDate.now()));
        }
        
        return problem;
    }

    private LocalDate getNextRevisionDate(int revisionLevel, LocalDate baseDate) {
        if (revisionLevel >= SR_INTERVALS_DAYS.length) return null;
        int daysToAdd = SR_INTERVALS_DAYS[revisionLevel];
        return baseDate.plus(daysToAdd, ChronoUnit.DAYS);
    }
}