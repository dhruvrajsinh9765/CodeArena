package com.codeArena.service;

import com.codeArena.entity.Problem;
import java.util.List;

public interface ProblemService {
    Problem saveProblem(Problem problem);
    List<Problem> getAllProblems();
    Problem getProblemById(Long id);
    Problem updateProblem(Long id, Problem problem);
    void deleteProblem(Long id);
    List<Problem> getProblemsByDifficulty(String difficulty);
}