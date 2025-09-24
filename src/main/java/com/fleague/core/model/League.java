package com.fleague.core.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class League {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leagueId;
    private String name;
    private String country;
    private String level;

    @OneToMany(mappedBy = "league", cascade = CascadeType.ALL)
    private List<Season> seasons = new ArrayList<>();
}
