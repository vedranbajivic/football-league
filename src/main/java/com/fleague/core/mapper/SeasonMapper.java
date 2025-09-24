package com.fleague.core.mapper;

import com.fleague.core.dto.MatchDTO;
import com.fleague.core.dto.SeasonDTO;
import com.fleague.core.dto.TeamDTO;
import com.fleague.core.model.League;
import com.fleague.core.model.Season;
import com.fleague.core.repository.LeagueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SeasonMapper {
    private final TeamMapper teamMapper;
    private final MatchMapper matchMapper;
    private final LeagueRepository leagueRepository;

    @Autowired
    public SeasonMapper(TeamMapper teamMapper, MatchMapper matchMapper, LeagueRepository leagueRepository) {
        this.teamMapper = teamMapper;
        this.matchMapper = matchMapper;
        this.leagueRepository = leagueRepository;
    }

    public SeasonDTO toDTO(Season season) {
        if (season == null) return null;

        List<TeamDTO> teams = (season.getTeams() != null)
                ? season.getTeams().stream().map(teamMapper::toDTO).collect(Collectors.toList())
                : Collections.emptyList();

        List<MatchDTO> matches = (season.getMatches() != null)
                ? season.getMatches().stream().map(matchMapper::toDTO).collect(Collectors.toList())
                : Collections.emptyList();

        SeasonDTO dto = new SeasonDTO();
        dto.setSeasonId(season.getSeasonId());
        dto.setName(season.getName());
        dto.setStartDate(season.getStartDate());
        dto.setEndDate(season.getEndDate());
        dto.setNumberOfTeams(season.getNumberOfTeams());
        dto.setLeagueId(season.getLeague().getLeagueId());
        dto.setTeams(teams);
        dto.setMatches(matches);

        return dto;
    }

    public Season toEntity(SeasonDTO dto) {
        if (dto == null) return null;

        Season season = new Season();
        season.setSeasonId(dto.getSeasonId());
        season.setName(dto.getName());
        season.setStartDate(dto.getStartDate());
        season.setEndDate(dto.getEndDate());
        season.setNumberOfTeams(dto.getNumberOfTeams());

        if (dto.getLeagueId() != null) {
            League league = leagueRepository.findById(dto.getLeagueId())
                    .orElseThrow(() -> new RuntimeException("League not found with id " + dto.getLeagueId()));
            season.setLeague(league);
        }

        if (dto.getTeams() != null) {
            season.setTeams(dto.getTeams().stream().map(teamMapper::toEntity).collect(Collectors.toList()));
        }

        if (dto.getMatches() != null) {
            season.setMatches(dto.getMatches().stream().map(matchMapper::toEntity).collect(Collectors.toList()));
        }

        return season;
    }
}
