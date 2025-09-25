package com.fleague.core.service;

import com.fleague.core.dto.LeagueDTO;
import com.fleague.core.mapper.LeagueMapper;
import com.fleague.core.model.League;
import com.fleague.core.repository.LeagueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeagueService {
    private final LeagueRepository leagueRepository;
    private final LeagueMapper leagueMapper;

    public LeagueDTO addLeague(LeagueDTO dto) {
        League entity = leagueMapper.toEntity(dto);
        return leagueMapper.toDTO(leagueRepository.save(entity));
    }

    public List<LeagueDTO> addLeagues(List<LeagueDTO> dtos) {
        List<League> entities = dtos.stream().map(leagueMapper::toEntity).toList();
        return leagueRepository.saveAll(entities).stream().map(leagueMapper::toDTO).toList();
    }

    public LeagueDTO getLeagueById(Long id) {
        return leagueRepository.findById(id).map(leagueMapper::toDTO).orElse(null);
    }

    public List<LeagueDTO> getAllLeagues() {
        return leagueRepository.findAll().stream().map(leagueMapper::toDTO).toList();
    }

    public LeagueDTO updateLeague(LeagueDTO dto) {
        League existing = leagueRepository.findById(dto.getLeagueId()).orElse(null);
        if (existing == null) return null;

        existing.setName(dto.getName());
        existing.setCountry(dto.getCountry());
        existing.setLevel(dto.getLevel());

        return leagueMapper.toDTO(leagueRepository.save(existing));
    }

    public boolean deleteLeague(Long id) {
        if (leagueRepository.existsById(id)) {
            leagueRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Long> deleteLeagues(List<Long> ids) {
        List<League> leaguesToDelete = leagueRepository.findAllById(ids);
        leagueRepository.deleteAll(leaguesToDelete);
        return leaguesToDelete.stream()
                .map(League::getLeagueId)
                .toList();
    }
}
