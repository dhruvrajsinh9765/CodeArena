package com.codeArena.controller;

import com.codeArena.entity.Problem;
import com.codeArena.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProblemController {

    private final ProblemService problemService;

    @Autowired
    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @PostMapping("/problems")
    public ResponseEntity<String> saveProblem(@RequestBody Problem problem) {
        problemService.saveProblem(problem);
        return ResponseEntity.status(HttpStatus.CREATED).body("Problem created successfully!");
    }

    @GetMapping("/problems")
    public ResponseEntity<List<Problem>> getAllProblems() {
        return ResponseEntity.ok(problemService.getAllProblems());
    }

    @GetMapping("/problems/{id}")
    public ResponseEntity<Problem> getProblemById(@PathVariable Long id) {
        return ResponseEntity.ok(problemService.getProblemById(id));
    }

    @PutMapping("/problems/{id}")
    public ResponseEntity<String> updateProblem(@PathVariable Long id,
                                                @RequestBody Problem problem) {
        problemService.updateProblem(id, problem);
        return ResponseEntity.ok("Problem updated successfully!");
    }

    @DeleteMapping("/problems/{id}")
    public ResponseEntity<String> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        return ResponseEntity.ok("Problem deleted successfully!");
    }

    @GetMapping("/problems/difficulty/{difficulty}")
    public ResponseEntity<List<Problem>> getProblemsByDifficulty(@PathVariable String difficulty) {
        return ResponseEntity.ok(problemService.getProblemsByDifficulty(difficulty));
    }
}