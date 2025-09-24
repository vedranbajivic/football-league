package com.fleague.core.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Season {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seasonId;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfTeams;

    @ManyToOne
    @JoinColumn(name = "leagueId")
    private League league;

    @OneToMany(mappedBy = "season", cascade = CascadeType.ALL)
    private List<Team> teams = new ArrayList<>();

    @OneToMany(mappedBy = "season", cascade = CascadeType.ALL)
    private List<Player> players = new ArrayList<>();

    @OneToMany(mappedBy = "season", cascade = CascadeType.ALL)
    private List<Match> matches = new ArrayList<>();
}
