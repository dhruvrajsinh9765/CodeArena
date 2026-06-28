package com.codeArena.repository;

import com.codeArena.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByParticipant_Id(Long participantId);
    List<Submission> findByProblem_Id(Long problemId);
}