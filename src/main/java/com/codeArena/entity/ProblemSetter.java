package com.codeArena.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "problem_setters")
public class ProblemSetter extends User {

    @Column
    private String organization;

    @Column
    private int totalProblemsCreated;
}