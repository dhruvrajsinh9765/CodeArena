package com.codeArena.service;

import com.codeArena.entity.ProblemSetter;
import com.codeArena.entity.User;
import com.codeArena.repository.ProblemSetterRepository;
import com.codeArena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;

@Service
public class ProblemSetterServiceImpl implements ProblemSetterService {

    private final ProblemSetterRepository problemSetterRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public ProblemSetterServiceImpl(ProblemSetterRepository problemSetterRepository,
                                    UserRepository userRepository,
                                    BCryptPasswordEncoder passwordEncoder) {
        this.problemSetterRepository = problemSetterRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public ProblemSetter saveProblemSetter(ProblemSetter problemSetter) {

        // Business Rule 1: Username must be at least 3 characters
        if (problemSetter.getUsername() == null || problemSetter.getUsername().trim().length() < 3) {
            throw new RuntimeException("Username must be at least 3 characters long");
        }

        // Business Rule 2: Username must be unique
        if (userRepository.findByUsername(problemSetter.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists: " + problemSetter.getUsername());
        }

        //  Email validation
        if (problemSetter.getEmail() == null || problemSetter.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (userRepository.findByEmail(problemSetter.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + problemSetter.getEmail());
        }

        // Business Rule 3: Password must be at least 6 characters
        if (problemSetter.getPassword() == null || problemSetter.getPassword().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters long");
        }

        // Business Rule 4: Organization is required
        if (problemSetter.getOrganization() == null || problemSetter.getOrganization().isBlank()) {
            throw new RuntimeException("Organization is required");
        }

        problemSetter.setPassword(passwordEncoder.encode(problemSetter.getPassword()));
        problemSetter.setRole(User.Role.ROLE_PROBLEM_SETTER);
        problemSetter.setActive(true);
        problemSetter.setTotalProblemsCreated(0);

        return problemSetterRepository.save(problemSetter);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProblemSetter> getAllProblemSetters() {
        return problemSetterRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ProblemSetter getProblemSetterById(Long id) {

        ProblemSetter existing = problemSetterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProblemSetter not found with id: " + id));

        //  Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        //  Check role
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        //  If not admin, allow only self access
        if (!isAdmin && !existing.getUsername().equals(loggedInUsername)) {
            throw new RuntimeException("You can view only your own profile");
        }

        return existing;
    }

    @Override
    @Transactional
    public ProblemSetter updateProblemSetter(Long id, ProblemSetter problemSetter) {

        ProblemSetter existing = getProblemSetterById(id);

        // Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        //  Check role
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        //  Ownership check
        if (!isAdmin && !existing.getUsername().equals(loggedInUsername)) {
            throw new RuntimeException("You can update only your own profile");
        }

        //  Username validation
        if (problemSetter.getUsername() == null || problemSetter.getUsername().trim().length() < 3) {
            throw new RuntimeException("Username must be at least 3 characters long");
        }

        //  Username duplicate check (only if changed)
        if (!existing.getUsername().equals(problemSetter.getUsername()) &&
                userRepository.findByUsername(problemSetter.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists: " + problemSetter.getUsername());
        }

        // Email validation
        if (problemSetter.getEmail() == null || problemSetter.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        //  Email duplicate check (only if changed)
        if (!existing.getEmail().equals(problemSetter.getEmail()) &&
                userRepository.findByEmail(problemSetter.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + problemSetter.getEmail());
        }

        // Organization validation
        if (problemSetter.getOrganization() == null || problemSetter.getOrganization().isBlank()) {
            throw new RuntimeException("Organization is required");
        }

        existing.setUsername(problemSetter.getUsername());
        existing.setEmail(problemSetter.getEmail());
        existing.setOrganization(problemSetter.getOrganization());

        return problemSetterRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteProblemSetter(Long id) {
        ProblemSetter existing = getProblemSetterById(id);
        problemSetterRepository.delete(existing);
    }
}