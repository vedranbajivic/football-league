package com.fleague.service;

import com.fleague.dto.TeamDTO;
import com.fleague.mapper.TeamMapper;
import com.fleague.model.Team;
import com.fleague.repository.LeagueRepository;
import com.fleague.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamService {
    private final TeamRepository teamRepository;
    private final LeagueRepository leagueRepository;

    @Autowired
    public TeamService(TeamRepository teamRepository, LeagueRepository leagueRepository){
        this.teamRepository = teamRepository;
        this.leagueRepository = leagueRepository;
    }

    public List<TeamDTO> getTeams() {
        return teamRepository.findAll()
                .stream()
                .map(TeamMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TeamDTO addTeam(TeamDTO teamDTO) {
        Team team = TeamMapper.toEntity(teamDTO);

        if (teamDTO.getLeagueId() != null) {
            leagueRepository.findById(teamDTO.getLeagueId())
                    .ifPresent(team::setLeague);
        }else return null;
        if (team.getPlayers() != null) {
            team.getPlayers().forEach(player -> player.setTeam(team));
        }

        Team savedTeam = teamRepository.save(team);
        return TeamMapper.toDTO(savedTeam);
    }
}
