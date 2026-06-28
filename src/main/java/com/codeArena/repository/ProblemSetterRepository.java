package com.codeArena.repository;

import com.codeArena.entity.ProblemSetter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProblemSetterRepository extends JpaRepository<ProblemSetter, Long> {
    Optional<ProblemSetter> findByUsername(String username);
}