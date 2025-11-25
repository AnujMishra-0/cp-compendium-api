package com.anu.cpcompendiumapi.controller;

import com.anu.cpcompendiumapi.dto.ProblemRequestDTO;
import com.anu.cpcompendiumapi.entity.Problem;
import com.anu.cpcompendiumapi.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    @Autowired
    private ProblemService problemService;

    @GetMapping
    public List<Problem> getAllProblems(@RequestHeader("X-User-Id") Long userId) {
        return problemService.getAllProblems(userId);
    }

    @PostMapping
    public ResponseEntity<Problem> createProblem(@RequestHeader("X-User-Id") Long userId, @RequestBody ProblemRequestDTO dto) {
        Problem newProblem = problemService.createProblem(userId, dto);
        return new ResponseEntity<>(newProblem, HttpStatus.CREATED);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<Problem>> batchCreateProblems(@RequestHeader("X-User-Id") Long userId, @RequestBody List<ProblemRequestDTO> dtos) {
        List<Problem> newProblems = problemService.batchCreateProblems(userId, dtos);
        return new ResponseEntity<>(newProblems, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Problem> updateProblem(@PathVariable Long id, @RequestBody Problem problemDetails) {
        Problem updatedProblem = problemService.updateProblem(id, problemDetails);
        return ResponseEntity.ok(updatedProblem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        return ResponseEntity.noContent().build();
    }
}