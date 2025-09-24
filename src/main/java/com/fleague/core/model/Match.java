package com.fleague.core.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matchId;
    private Integer round;
    private LocalDate date;
    private Integer homeGoals;
    private Integer awayGoals;

    @ManyToOne
    @JoinColumn(name = "homeTeamId")
    private Team homeTeam;

    @ManyToOne
    @JoinColumn(name = "awayTeamId")
    private Team awayTeam;

    @ManyToOne
    @JoinColumn(name = "seasonId")
    private Season season;

    @OneToMany(mappedBy = "match", cascade = CascadeType.ALL)
    private List<PlayerMatchStats> playerMatches = new ArrayList<>();
}