package com.codeArena.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "participants")
public class Participant extends User {

    @Column
    private int totalSubmissions;

    @Column
    private int problemsSolved;

    @Column
    private int score;
}