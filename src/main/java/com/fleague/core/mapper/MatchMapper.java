package com.fleague.core.mapper;

import com.fleague.core.dto.MatchDTO;
import com.fleague.core.dto.PlayerMatchStatsDTO;
import com.fleague.core.model.Match;
import com.fleague.core.model.Season;
import com.fleague.core.model.Team;
import com.fleague.core.repository.SeasonRepository;
import com.fleague.core.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MatchMapper {
    private final PlayerMatchStatsMapper statsMapper;
    private final TeamRepository teamRepository;
    private final SeasonRepository seasonRepository;

    @Autowired
    public MatchMapper(PlayerMatchStatsMapper statsMapper, TeamRepository teamRepository, SeasonRepository seasonRepository) {
        this.statsMapper = statsMapper;
        this.teamRepository = teamRepository;
        this.seasonRepository = seasonRepository;
    }

    public MatchDTO toDTO(Match match) {
        if (match == null) return null;

        List<PlayerMatchStatsDTO> stats = (match.getPlayerMatches() != null)
                ? match.getPlayerMatches().stream().map(statsMapper::toDTO).collect(Collectors.toList())
                : Collections.emptyList();

        MatchDTO dto = new MatchDTO();
        dto.setMatchId(match.getMatchId());
        dto.setRound(match.getRound());
        dto.setDate(match.getDate());
        dto.setHomeGoals(match.getHomeGoals());
        dto.setAwayGoals(match.getAwayGoals());
        dto.setHomeTeamId(match.getHomeTeam().getTeamId());
        dto.setAwayTeamId(match.getAwayTeam().getTeamId());
        dto.setSeasonId(match.getSeason().getSeasonId());
        dto.setPlayerStats(stats);

        return dto;
    }

    public Match toEntity(MatchDTO dto) {
        if (dto == null) return null;

        Match match = new Match();
        match.setMatchId(dto.getMatchId());
        match.setRound(dto.getRound());
        match.setDate(dto.getDate());
        match.setHomeGoals(dto.getHomeGoals());
        match.setAwayGoals(dto.getAwayGoals());
        //TODO homeTeam, awayTeam i season postaviti kasnije u servisu

        if (dto.getSeasonId() != null) {
            Season season = seasonRepository.findById(dto.getSeasonId())
                    .orElseThrow(() -> new RuntimeException("Season not found with id " + dto.getSeasonId()));
            match.setSeason(season);
        }

        if (dto.getHomeTeamId() != null) {
            Team team = teamRepository.findById(dto.getHomeTeamId())
                    .orElseThrow(() -> new RuntimeException("Home team not found with id " + dto.getHomeTeamId()));
            match.setHomeTeam(team);
        }

        if (dto.getAwayTeamId() != null) {
            Team team = teamRepository.findById(dto.getAwayTeamId())
                    .orElseThrow(() -> new RuntimeException("Away team not found with id " + dto.getAwayTeamId()));
            match.setAwayTeam(team);
        }

        return match;
    }
}
