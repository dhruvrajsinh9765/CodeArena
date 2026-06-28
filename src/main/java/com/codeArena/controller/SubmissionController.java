package com.codeArena.controller;

import com.codeArena.entity.Submission;
import com.codeArena.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubmissionController {

    private final SubmissionService submissionService;

    @Autowired
    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/submissions")
    public ResponseEntity<String> saveSubmission(@RequestBody Submission submission) {
        submissionService.saveSubmission(submission);
        return ResponseEntity.status(HttpStatus.CREATED).body("Submission created successfully!");
    }

    @GetMapping("/submissions")
    public ResponseEntity<List<Submission>> getAllSubmissions() {
        return ResponseEntity.ok(submissionService.getAllSubmissions());
    }

    @GetMapping("/submissions/{id}")
    public ResponseEntity<Submission> getSubmissionById(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    @GetMapping("/submissions/participant/{participantId}")
    public ResponseEntity<List<Submission>> getByParticipant(@PathVariable Long participantId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByParticipant(participantId));
    }

    @GetMapping("/submissions/problem/{problemId}")
    public ResponseEntity<List<Submission>> getByProblem(@PathVariable Long problemId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByProblem(problemId));
    }
}