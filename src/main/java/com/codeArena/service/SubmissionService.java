package com.codeArena.service;

import com.codeArena.entity.Submission;
import java.util.List;

public interface SubmissionService {
    Submission saveSubmission(Submission submission);
    List<Submission> getAllSubmissions();
    Submission getSubmissionById(Long id);
    List<Submission> getSubmissionsByParticipant(Long participantId);
    List<Submission> getSubmissionsByProblem(Long problemId);
}