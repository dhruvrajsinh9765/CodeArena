package com.codeArena.service;

import com.codeArena.entity.Participant;
import com.codeArena.entity.Problem;
import com.codeArena.entity.Submission;
import com.codeArena.repository.ParticipantRepository;
import com.codeArena.repository.ProblemRepository;
import com.codeArena.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ParticipantRepository participantRepository;
    private final ProblemRepository problemRepository;

    @Autowired
    public SubmissionServiceImpl(SubmissionRepository submissionRepository,
                                 ParticipantRepository participantRepository,
                                 ProblemRepository problemRepository) {
        this.submissionRepository = submissionRepository;
        this.participantRepository = participantRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    @Transactional
    public Submission saveSubmission(Submission submission) {

        //  Get logged-in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loggedInUsername = auth.getName();

        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        Participant participant;

        if (isAdmin) {
            //  Admin can assign any participant
            participant = participantRepository.findById(submission.getParticipant().getId())
                    .orElseThrow(() -> new RuntimeException("Participant not found"));
        } else {
            //  Participant can only submit for themselves
            participant = participantRepository.findByUsername(loggedInUsername)
                    .orElseThrow(() -> new RuntimeException("Participant not found"));
        }


        Problem problem = problemRepository.findById(submission.getProblem().getId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        // Business Rule 1: Language must be valid
        String lang = submission.getLanguage();
        if (!lang.equalsIgnoreCase("JAVA") &&
                !lang.equalsIgnoreCase("C++") &&
                !lang.equalsIgnoreCase("PYTHON")) {
            throw new RuntimeException("Language must be JAVA, C++ or PYTHON");
        }

        String verdict = submission.getVerdict();
        if (!verdict.equalsIgnoreCase("ACCEPTED") &&
                !verdict.equalsIgnoreCase("WRONG_ANSWER") &&
                !verdict.equalsIgnoreCase("TIME_LIMIT_EXCEEDED")) {
            throw new RuntimeException("Verdict must be ACCEPTED, WRONG_ANSWER or TIME_LIMIT_EXCEEDED");
        }


        submission.setSubmittedAt(LocalDateTime.now());


        submission.setParticipant(participant);
        submission.setProblem(problem);

        participant.setTotalSubmissions(participant.getTotalSubmissions() + 1);

        if (verdict.equalsIgnoreCase("ACCEPTED")) {
            participant.setProblemsSolved(participant.getProblemsSolved() + 1);
            participant.setScore(participant.getScore() + problem.getMaxScore());
        }

        participantRepository.save(participant);

        return submissionRepository.save(submission);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Submission> getAllSubmissions() {
        return submissionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Submission getSubmissionById(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Submission> getSubmissionsByParticipant(Long participantId) {


        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant not found with id: " + participantId));


        return submissionRepository.findByParticipant_Id(participantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Submission> getSubmissionsByProblem(Long problemId) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found with id: " + problemId));

        return submissionRepository.findByProblem_Id(problemId);
    }
}