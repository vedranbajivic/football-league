package com.fleague.core.service;

import com.fleague.core.dto.PlayerDTO;
import com.fleague.core.mapper.PlayerMapper;
import com.fleague.core.model.Player;
import com.fleague.core.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public PlayerDTO addPlayer(PlayerDTO dto) {
        Player entity = playerMapper.toEntity(dto);
        return playerMapper.toDTO(playerRepository.save(entity));
    }

    public List<PlayerDTO> addPlayers(List<PlayerDTO> dtos) {
        List<Player> entities = dtos.stream().map(playerMapper::toEntity).toList();
        return playerRepository.saveAll(entities).stream().map(playerMapper::toDTO).toList();
    }

    public List<PlayerDTO> getAllPlayers() {
        return playerRepository.findAll().stream().map(playerMapper::toDTO).toList();
    }
}
