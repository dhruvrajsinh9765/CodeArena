package com.codeArena.controller;

import com.codeArena.entity.ProblemSetter;
import com.codeArena.service.ProblemSetterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Validated
public class ProblemSetterController {

    private final ProblemSetterService problemSetterService;

    @Autowired
    public ProblemSetterController(ProblemSetterService problemSetterService) {
        this.problemSetterService = problemSetterService;
    }

    // POST /api/problemsetters
    @PostMapping("/problemsetters")
    public ResponseEntity<ProblemSetter> saveProblemSetter(@Valid @RequestBody ProblemSetter problemSetter) {
        ProblemSetter saved = problemSetterService.saveProblemSetter(problemSetter);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/problemsetters
    @GetMapping("/problemsetters")
    public ResponseEntity<List<ProblemSetter>> getAllProblemSetters() {
        return ResponseEntity.ok(problemSetterService.getAllProblemSetters());
    }

    // GET /api/problemsetters/{id}
    @GetMapping("/problemsetters/{id}")
    public ResponseEntity<ProblemSetter> getProblemSetterById(@PathVariable Long id) {
        ProblemSetter problemSetter = problemSetterService.getProblemSetterById(id);
        if (problemSetter == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(problemSetter);
    }

    // PUT /api/problemsetters/{id}
    @PutMapping("/problemsetters/{id}")
    public ResponseEntity<ProblemSetter> updateProblemSetter(@PathVariable Long id,
                                                             @Valid @RequestBody ProblemSetter problemSetter) {
        ProblemSetter updated = problemSetterService.updateProblemSetter(id, problemSetter);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/problemsetters/{id}
    @DeleteMapping("/problemsetters/{id}")
    public ResponseEntity<String> deleteProblemSetter(@PathVariable Long id) {
        problemSetterService.deleteProblemSetter(id);
        return ResponseEntity.ok("Deleted problem setter with id = " + id);
    }
}