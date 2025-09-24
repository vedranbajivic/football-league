package com.fleague.core.service;

import com.fleague.core.dto.PlayerMatchStatsDTO;
import com.fleague.core.mapper.PlayerMatchStatsMapper;
import com.fleague.core.model.PlayerMatchStats;
import com.fleague.core.repository.PlayerMatchStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerMatchStatsService {
    private final PlayerMatchStatsRepository statsRepository;
    private final PlayerMatchStatsMapper statsMapper;

    public PlayerMatchStatsDTO addPlayerMatchStats(PlayerMatchStatsDTO dto) {
        PlayerMatchStats entity = statsMapper.toEntity(dto);
        return statsMapper.toDTO(statsRepository.save(entity));
    }

    public List<PlayerMatchStatsDTO> addPlayersMatchStats(List<PlayerMatchStatsDTO> dtos) {
        List<PlayerMatchStats> entities = dtos.stream().map(statsMapper::toEntity).toList();
        return statsRepository.saveAll(entities).stream().map(statsMapper::toDTO).toList();
    }

    public List<PlayerMatchStatsDTO> getAllStats() {
        return statsRepository.findAll().stream().map(statsMapper::toDTO).toList();
    }
}
