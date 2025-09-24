package com.fleague.core.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long playerId;
    private String firstName;
    private String lastName;

    @ManyToOne
    @JoinColumn(name = "teamId")
    private Team team;

    @ManyToOne
    @JoinColumn(name = "seasonId")
    private Season season;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
    private List<PlayerMatchStats> matchStats = new ArrayList<>();
}
