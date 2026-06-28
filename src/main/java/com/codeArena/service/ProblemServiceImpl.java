package com.codeArena.service;

import com.codeArena.entity.Problem;
import com.codeArena.entity.ProblemSetter;
import com.codeArena.repository.ProblemRepository;
import com.codeArena.repository.ProblemSetterRepository;
import com.codeArena.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
 import java.util.List;

@Service
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository problemRepository;
    private final ProblemSetterRepository problemSetterRepository;
    private final SubmissionRepository submissionRepository;

    @Autowired
    public ProblemServiceImpl(ProblemRepository problemRepository,
                              ProblemSetterRepository problemSetterRepository,SubmissionRepository submissionRepository) {
        this.problemRepository = problemRepository;
        this.problemSetterRepository = problemSetterRepository;
        this.submissionRepository=submissionRepository;
    }


    @Override
    @Transactional
    public Problem saveProblem(Problem problem) {

        // 🔐 Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        ProblemSetter ps;

        if (isAdmin) {
            // Admin can assign any setter (from request)
            ps = problemSetterRepository.findById(problem.getProblemSetter().getId())
                    .orElseThrow(() -> new RuntimeException("ProblemSetter not found"));
        } else {
            //  Setter can only assign themselves
            ps = problemSetterRepository.findByUsername(loggedInUsername)
                    .orElseThrow(() -> new RuntimeException("ProblemSetter not found"));
        }

        // Business Rule: Difficulty
        String difficulty = problem.getDifficulty();
        if (!difficulty.equalsIgnoreCase("EASY") &&
                !difficulty.equalsIgnoreCase("MEDIUM") &&
                !difficulty.equalsIgnoreCase("HARD")) {
            throw new RuntimeException("Difficulty must be EASY, MEDIUM or HARD");
        }

        // Business Rule: Max score
        if (problem.getMaxScore() <= 0) {
            throw new RuntimeException("Max score must be greater than 0");
        }

        // Update count
        ps.setTotalProblemsCreated(ps.getTotalProblemsCreated() + 1);
        problemSetterRepository.save(ps);

        problem.setProblemSetter(ps);

        return problemRepository.save(problem);
    }
    @Override
    @Transactional(readOnly = true)
    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Problem getProblemById(Long id) {
        return problemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem not found with id: " + id));
    }

    @Override
    @Transactional
    public Problem updateProblem(Long id, Problem problem) {

        Problem existing = getProblemById(id);

        // Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        // Check role
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        // Ownership check
        if (!isAdmin &&
                !existing.getProblemSetter().getUsername().equals(loggedInUsername)) {
            throw new RuntimeException("You can update only your own problems");
        }

        // Business Rule: Difficulty
        String difficulty = problem.getDifficulty();
        if (!difficulty.equalsIgnoreCase("EASY") &&
                !difficulty.equalsIgnoreCase("MEDIUM") &&
                !difficulty.equalsIgnoreCase("HARD")) {
            throw new RuntimeException("Difficulty must be EASY, MEDIUM or HARD");
        }

        // Business Rule: Max score
        if (problem.getMaxScore() <= 0) {
            throw new RuntimeException("Max score must be greater than 0");
        }

        existing.setTitle(problem.getTitle());
        existing.setDescription(problem.getDescription());
        existing.setDifficulty(problem.getDifficulty());
        existing.setMaxScore(problem.getMaxScore());

        return problemRepository.save(existing);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Problem> getProblemsByDifficulty(String difficulty) {
        if (!difficulty.equalsIgnoreCase("EASY") &&
                !difficulty.equalsIgnoreCase("MEDIUM") &&
                !difficulty.equalsIgnoreCase("HARD")) {
            throw new RuntimeException("Difficulty must be EASY, MEDIUM or HARD");
        }
        return problemRepository.findByDifficulty(difficulty);
    }

    @Override
    @Transactional
    public void deleteProblem(Long id) {
        Problem existing = getProblemById(id);

        // Business Rule: Decrement problem setter's count
        ProblemSetter ps = existing.getProblemSetter();
        if (ps.getTotalProblemsCreated() > 0) {
            ps.setTotalProblemsCreated(ps.getTotalProblemsCreated() - 1);
            problemSetterRepository.save(ps);
        }

        // Delete all submissions related to this problem first
        submissionRepository.deleteAll(submissionRepository.findByProblem_Id(id));

        problemRepository.delete(existing);
    }
}