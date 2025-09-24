package com.fleague.core.service;

import com.fleague.core.dto.SeasonDTO;
import com.fleague.core.mapper.SeasonMapper;
import com.fleague.core.model.Season;
import com.fleague.core.repository.SeasonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeasonService {
    private final SeasonRepository seasonRepository;
    private final SeasonMapper seasonMapper;

    public SeasonDTO addSeason(SeasonDTO dto) {
        Season entity = seasonMapper.toEntity(dto);
        return seasonMapper.toDTO(seasonRepository.save(entity));
    }

    public List<SeasonDTO> addSeasons(List<SeasonDTO> dtos) {
        List<Season> entities = dtos.stream().map(seasonMapper::toEntity).toList();
        return seasonRepository.saveAll(entities).stream().map(seasonMapper::toDTO).toList();
    }

    public List<SeasonDTO> getAllSeasons() {
        return seasonRepository.findAll().stream().map(seasonMapper::toDTO).toList();
    }
}
