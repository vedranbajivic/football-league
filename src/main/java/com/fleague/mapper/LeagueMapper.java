package com.fleague.mapper;

import com.fleague.dto.LeagueDTO;
import com.fleague.model.League;

import java.util.stream.Collectors;

public class LeagueMapper {
    public static LeagueDTO toDTO(League league) {
        if (league == null) return null;

        return new LeagueDTO(
                league.getLeagueId(),
                league.getName(),
                league.getCountry(),
                league.getLevel(),
                league.getTeams() != null
                        ? league.getTeams().stream()
                        .map(TeamMapper::toDTO)
                        .collect(Collectors.toList())
                        : null
        );
    }

    public static League toEntity(LeagueDTO dto) {
        if (dto == null) return null;

        League league = new League();
        league.setLeagueId(dto.getLeagueId());
        league.setName(dto.getName());
        league.setCountry(dto.getCountry());
        league.setLevel(dto.getLevel());

        if (dto.getTeams() != null) {
            league.setTeams(
                    dto.getTeams().stream()
                            .map(TeamMapper::toEntity)
                            .collect(Collectors.toList())
            );
        }

        return league;
    }
}
