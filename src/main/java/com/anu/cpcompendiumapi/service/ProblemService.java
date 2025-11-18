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

    // --- CRUD Methods ---

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    public Problem createProblem(ProblemRequestDTO dto) {
        Problem problem = mapDtoToNewProblem(dto);
        return problemRepository.save(problem);
    }

    public List<Problem> batchCreateProblems(List<ProblemRequestDTO> dtos) {
        List<Problem> newProblems = dtos.stream()
                .map(this::mapDtoToNewProblem)
                .collect(Collectors.toList());
        return problemRepository.saveAll(newProblems);
    }

    public Problem updateProblem(Long id, Problem problemDetails) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Problem not found with id: " + id));

        // Update all fields as per the API doc (frontend sends the full object)
        problem.setName(problemDetails.getName());
        problem.setUrl(problemDetails.getUrl());
        problem.setSource(problemDetails.getSource());
        problem.setDifficulty(problemDetails.getDifficulty());
        problem.setRating(problemDetails.getRating());
        problem.setRemarks(problemDetails.getRemarks());
        problem.setSubmissionLink(problemDetails.getSubmissionLink());
        problem.setRevisionLevel(problemDetails.getRevisionLevel());
        problem.setNextRevisionDate(problemDetails.getNextRevisionDate());
        // We don't update addedAt

        return problemRepository.save(problem);
    }

    public void deleteProblem(Long id) {
        if (!problemRepository.existsById(id)) {
            throw new EntityNotFoundException("Problem not found with id: " + id);
        }
        problemRepository.deleteById(id);
    }

    // --- Helper Methods ---

    private Problem mapDtoToNewProblem(ProblemRequestDTO dto) {
        Problem problem = new Problem();
        problem.setName(dto.getName());
        problem.setUrl(dto.getUrl());
        problem.setSource(dto.getSource());
        problem.setDifficulty(dto.getDifficulty());
        problem.setRating(dto.getRating());
        problem.setRemarks(dto.getRemarks());
        problem.setSubmissionLink(dto.getSubmissionLink());

        // Set backend-managed fields
        problem.setAddedAt(Instant.now());
        problem.setRevisionLevel(0);
        problem.setNextRevisionDate(getNextRevisionDate(0, LocalDate.now()));
        return problem;
    }

    private LocalDate getNextRevisionDate(int revisionLevel, LocalDate baseDate) {
        if (revisionLevel >= SR_INTERVALS_DAYS.length) {
            return null; // Completed
        }
        int daysToAdd = SR_INTERVALS_DAYS[revisionLevel];
        return baseDate.plus(daysToAdd, ChronoUnit.DAYS);
    }
}