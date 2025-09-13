package com.fleague.mapper;

import com.fleague.dto.PlayerDTO;
import com.fleague.model.Player;

public class PlayerMapper {
    public static PlayerDTO toDTO(Player player) {
        if (player == null) return null;

        return new PlayerDTO(
                player.getPlayerId(),
                player.getFirstName(),
                player.getLastName(),
                player.getTeam() != null ? player.getTeam().getTeamId() : null
        );
    }

    public static Player toEntity(PlayerDTO dto) {
        if (dto == null) return null;

        Player player = new Player();
        player.setPlayerId(dto.getPlayerId());
        player.setFirstName(dto.getFirstName());
        player.setLastName(dto.getLastName());
        return player;
    }
}
