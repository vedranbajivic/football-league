package com.fleague.core.mapper;

import com.fleague.core.dto.PlayerDTO;
import com.fleague.core.dto.TeamDTO;
import com.fleague.core.model.Season;
import com.fleague.core.model.Team;
import com.fleague.core.repository.SeasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TeamMapper {
    private final PlayerMapper playerMapper;
    private final SeasonRepository seasonRepository;

    @Autowired
    public TeamMapper(PlayerMapper playerMapper,SeasonRepository seasonRepository) {
        this.playerMapper = playerMapper;
        this.seasonRepository = seasonRepository;
    }

    public TeamDTO toDTO(Team team) {
        if (team == null) return null;

        List<PlayerDTO> players = (team.getPlayers() != null)
                ? team.getPlayers().stream().map(playerMapper::toDTO).collect(Collectors.toList())
                : Collections.emptyList();

        TeamDTO dto = new TeamDTO();
        dto.setTeamId(team.getTeamId());
        dto.setName(team.getName());
        dto.setCity(team.getCity());
        dto.setStadium(team.getStadium());
        dto.setSeasonId(team.getSeason().getSeasonId());
        dto.setPlayers(players);

        return dto;
    }

    public Team toEntity(TeamDTO dto) {
        if (dto == null) return null;

        Team team = new Team();
        team.setTeamId(dto.getTeamId());
        team.setName(dto.getName());
        team.setCity(dto.getCity());
        team.setStadium(dto.getStadium());

        if (dto.getSeasonId() != null) {
            Season season = seasonRepository.findById(dto.getSeasonId())
                    .orElseThrow(() -> new RuntimeException("Season not found with id " + dto.getSeasonId()));
            team.setSeason(season);
        }

        if (dto.getPlayers() != null) {
            team.setPlayers(dto.getPlayers().stream().map(playerMapper::toEntity).collect(Collectors.toList()));
        }

        return team;
    }
}
