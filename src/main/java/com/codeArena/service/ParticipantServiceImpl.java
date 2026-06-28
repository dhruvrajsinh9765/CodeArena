package com.codeArena.service;

import com.codeArena.entity.Participant;
import com.codeArena.entity.User;
import com.codeArena.repository.ParticipantRepository;
import com.codeArena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;

@Service
public class ParticipantServiceImpl implements ParticipantService {

    private final ParticipantRepository participantRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public ParticipantServiceImpl(ParticipantRepository participantRepository,
                                  UserRepository userRepository,
                                  BCryptPasswordEncoder passwordEncoder) {
        this.participantRepository = participantRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Participant saveParticipant(Participant participant) {

        // Business Rule 1: Username must be at least 3 characters
        if (participant.getUsername() == null || participant.getUsername().trim().length() < 3) {
            throw new RuntimeException("Username must be at least 3 characters long");
        }

        // Business Rule 2: Username must be unique
        if (userRepository.findByUsername(participant.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists: " + participant.getUsername());
        }

        // Business Rule 3: Email must be unique
        if (participant.getEmail() == null || participant.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (userRepository.findByEmail(participant.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + participant.getEmail());
        }

        // Business Rule 4: Password must be at least 6 characters
        if (participant.getPassword() == null || participant.getPassword().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters long");
        }

        // Auto set fields
        participant.setPassword(passwordEncoder.encode(participant.getPassword()));
        participant.setRole(User.Role.ROLE_PARTICIPANT);
        participant.setActive(true);
        participant.setScore(0);
        participant.setTotalSubmissions(0);
        participant.setProblemsSolved(0);

        return participantRepository.save(participant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Participant getParticipantById(Long id) {

        Participant existing = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant not found with id: " + id));

        return existing;
    }

    @Override
    @Transactional
    public Participant updateParticipant(Long id, Participant participant) {

        Participant existing = getParticipantById(id); // already includes security check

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
        // Business Rule: Username must be at least 3 characters
        if (participant.getUsername() == null || participant.getUsername().trim().length() < 3) {
            throw new RuntimeException("Username must be at least 3 characters long");
        }

        existing.setUsername(participant.getUsername());
        existing.setEmail(participant.getEmail());

        return participantRepository.save(existing);
    }
    @Override
    @Transactional
    public void deleteParticipant(Long id) {
        Participant existing = getParticipantById(id);
        participantRepository.delete(existing);
    }
}