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
// We use the global WebConfig (WebConfig.java) for CORS,
// so we don't need the @CrossOrigin annotation here.
public class ProblemController {

    @Autowired
    private ProblemService problemService;

    /**
     * GET /api/problems
     * Fetches all problems.
     * Mapped to API Doc 1.1
     */
    @GetMapping
    public List<Problem> getAllProblems() {
        return problemService.getAllProblems();
    }

    /**
     * POST /api/problems
     * Creates a new problem from a DTO.
     * Mapped to API Doc 1.2
     */
    @PostMapping
    public ResponseEntity<Problem> createProblem(@RequestBody ProblemRequestDTO dto) {
        Problem newProblem = problemService.createProblem(dto);
        // Return 201 Created status with the new problem in the body
        return new ResponseEntity<>(newProblem, HttpStatus.CREATED);
    }

    /**
     * POST /api/problems/batch
     * Creates multiple problems from a list of DTOs.
     * Mapped to API Doc 1.5
     */
    @PostMapping("/batch")
    public ResponseEntity<List<Problem>> batchCreateProblems(@RequestBody List<ProblemRequestDTO> dtos) {
        List<Problem> newProblems = problemService.batchCreateProblems(dtos);
        // Return 201 Created status with the list of new problems
        return new ResponseEntity<>(newProblems, HttpStatus.CREATED);
    }

    /**
     * PUT /api/problems/{id}
     * Updates an existing problem.
     * Mapped to API Doc 1.3
     */
    @PutMapping("/{id}")
    public ResponseEntity<Problem> updateProblem(@PathVariable Long id, @RequestBody Problem problemDetails) {
        // The frontend sends the *entire* problem object for updates
        Problem updatedProblem = problemService.updateProblem(id, problemDetails);
        return ResponseEntity.ok(updatedProblem);
    }

    /**
     * DELETE /api/problems/{id}
     * Deletes a problem by its ID.
     * Mapped to API Doc 1.4
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        // Return 204 No Content status
        return ResponseEntity.noContent().build();
    }
}