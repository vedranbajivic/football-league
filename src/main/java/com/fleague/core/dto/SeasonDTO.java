package com.fleague.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeasonDTO {
    private Long seasonId;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfTeams;
    private Long leagueId;

    private List<TeamDTO> teams;
    private List<MatchDTO> matches;
}
