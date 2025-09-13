package com.fleague.service;

import com.fleague.dto.LeagueDTO;
import com.fleague.mapper.LeagueMapper;
import com.fleague.model.League;
import com.fleague.repository.LeagueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeagueService {
    private final LeagueRepository leagueRepository;

    @Autowired
    public LeagueService(LeagueRepository leagueRepository){
        this.leagueRepository = leagueRepository;
    }

    public List<LeagueDTO> getLeagues(){
        return leagueRepository.findAll()
                .stream()
                .map(LeagueMapper::toDTO)
                .collect(Collectors.toList());
    }

    public LeagueDTO addLeague(LeagueDTO  leagueDTO) {
        League league = LeagueMapper.toEntity(leagueDTO);

        if(league.getTeams() != null){
            league.getTeams().forEach(team -> {
                team.setLeague(league);
                if(team.getPlayers() != null){
                    team.getPlayers().forEach(player -> player.setTeam(team));
                }
            });
        }

        League savedLeague = leagueRepository.save(league);
        return LeagueMapper.toDTO(savedLeague);
    }
}
