package com.fleague.core.mapper;

import com.fleague.core.dto.PlayerDTO;
import com.fleague.core.model.Player;
import com.fleague.core.model.Season;
import com.fleague.core.model.Team;
import com.fleague.core.repository.SeasonRepository;
import com.fleague.core.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlayerMapper {
    private final TeamRepository teamRepository;
    private final SeasonRepository seasonRepository;

    @Autowired
    public PlayerMapper(TeamRepository teamRepository,SeasonRepository seasonRepository) {
        this.teamRepository = teamRepository;
        this.seasonRepository = seasonRepository;
    }

    public PlayerDTO toDTO(Player player) {
        if (player == null) return null;

        PlayerDTO dto = new PlayerDTO();
        dto.setPlayerId(player.getPlayerId());
        dto.setFirstName(player.getFirstName());
        dto.setLastName(player.getLastName());
        dto.setTeamId(player.getTeam().getTeamId());
        dto.setSeasonId(player.getSeason().getSeasonId());

        return dto;
    }

    public Player toEntity(PlayerDTO dto) {
        if (dto == null) return null;

        Player player = new Player();
        player.setPlayerId(dto.getPlayerId());
        player.setFirstName(dto.getFirstName());
        player.setLastName(dto.getLastName());
        //TODO team i season treba postaviti kasnije iz servisa

        if (dto.getSeasonId() != null) {
            Season season = seasonRepository.findById(dto.getSeasonId())
                    .orElseThrow(() -> new RuntimeException("Season not found with id " + dto.getSeasonId()));
            player.setSeason(season);
        }

        if (dto.getTeamId() != null) {
            Team team = teamRepository.findById(dto.getTeamId())
                    .orElseThrow(() -> new RuntimeException("Team not found with id " + dto.getTeamId()));
            player.setTeam(team);
        }
        return player;
    }
}
