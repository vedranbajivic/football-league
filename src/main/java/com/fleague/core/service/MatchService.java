package com.fleague.core.service;


import com.fleague.core.dto.MatchDTO;
import com.fleague.core.mapper.MatchMapper;
import com.fleague.core.model.Match;
import com.fleague.core.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchService {
    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;

    public MatchDTO addMatch(MatchDTO dto) {
        Match entity = matchMapper.toEntity(dto);
        return matchMapper.toDTO(matchRepository.save(entity));
    }

    public List<MatchDTO> addMatches(List<MatchDTO> dtos) {
        List<Match> entities = dtos.stream().map(matchMapper::toEntity).toList();
        return matchRepository.saveAll(entities).stream().map(matchMapper::toDTO).toList();
    }

    public List<MatchDTO> getAllMatches() {
        return matchRepository.findAll().stream().map(matchMapper::toDTO).toList();
    }
}
