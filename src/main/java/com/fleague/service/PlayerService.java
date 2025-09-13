package com.fleague.service;

import com.fleague.dto.PlayerDTO;
import com.fleague.mapper.PlayerMapper;
import com.fleague.model.Player;
import com.fleague.repository.PlayerRepository;
import com.fleague.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;


    @Autowired
    public PlayerService(PlayerRepository playerRepository, TeamRepository teamRepository){
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
    }

    public List<PlayerDTO> getPlayers() {
        return playerRepository.findAll()
                .stream()
                .map(PlayerMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PlayerDTO addPlayer(PlayerDTO playerDTO) {
        Player player = PlayerMapper.toEntity(playerDTO);

        if (playerDTO.getTeamId() != null) {
            teamRepository.findById(playerDTO.getTeamId())
                    .ifPresent(player::setTeam);
        }else return null;

        Player savedPlayer = playerRepository.save(player);
        return PlayerMapper.toDTO(savedPlayer);
    }

}
