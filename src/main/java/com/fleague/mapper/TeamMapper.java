package com.fleague.mapper;

import com.fleague.dto.TeamDTO;
import com.fleague.model.Team;

import java.util.stream.Collectors;

public class TeamMapper {

    public static TeamDTO toDTO(Team team) {
        if (team == null) return null;

        return new TeamDTO(
                team.getTeamId(),
                team.getName(),
                team.getCity(),
                team.getLeague() != null ? team.getLeague().getLeagueId() : null,
                team.getPlayers() != null
                        ? team.getPlayers().stream()
                        .map(PlayerMapper::toDTO)
                        .collect(Collectors.toList())
                        : null
        );
    }

    public static Team toEntity(TeamDTO dto) {
        if (dto == null) return null;

        Team team = new Team();
        team.setTeamId(dto.getTeamId());
        team.setName(dto.getName());
        team.setCity(dto.getCity());

        if (dto.getPlayers() != null) {
            team.setPlayers(
                    dto.getPlayers().stream()
                            .map(PlayerMapper::toEntity)
                            .collect(Collectors.toList())
            );
        }
        return team;
    }
}
