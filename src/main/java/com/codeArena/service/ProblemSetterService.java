package com.codeArena.service;

import com.codeArena.entity.ProblemSetter;
import java.util.List;

public interface ProblemSetterService {
    ProblemSetter saveProblemSetter(ProblemSetter problemSetter);
    List<ProblemSetter> getAllProblemSetters();
    ProblemSetter getProblemSetterById(Long id);
    ProblemSetter updateProblemSetter(Long id, ProblemSetter problemSetter);
    void deleteProblemSetter(Long id);
}