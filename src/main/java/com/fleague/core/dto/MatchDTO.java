package com.fleague.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchDTO {
    private Long matchId;
    private Integer round;
    private LocalDate date;
    private Integer homeGoals;
    private Integer awayGoals;
    private Long homeTeamId;
    private Long awayTeamId;
    private Long seasonId;

    private List<PlayerMatchStatsDTO> playerStats;
}