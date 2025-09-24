package com.fleague.core.service;

import com.fleague.core.dto.TeamDTO;
import com.fleague.core.mapper.TeamMapper;
import com.fleague.core.model.Team;
import com.fleague.core.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {
    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    public TeamDTO addTeam(TeamDTO dto) {
        Team entity = teamMapper.toEntity(dto);
        return teamMapper.toDTO(teamRepository.save(entity));
    }

    public List<TeamDTO> addTeams(List<TeamDTO> dtos) {
        List<Team> entities = dtos.stream().map(teamMapper::toEntity).toList();
        return teamRepository.saveAll(entities).stream().map(teamMapper::toDTO).toList();
    }

    public List<TeamDTO> getAllTeams() {
        return teamRepository.findAll().stream().map(teamMapper::toDTO).toList();
    }
}
