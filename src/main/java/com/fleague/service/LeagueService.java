package com.fleague.service;

import com.fleague.model.League;
import com.fleague.repository.LeagueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LeagueService {
    private final LeagueRepository leagueRepository;

    @Autowired
    public LeagueService(LeagueRepository leagueRepository){
        this.leagueRepository = leagueRepository;
    }

    public List<League> getLeagues(){
        return leagueRepository.findAll();
    }

    public League addLeague(League league) {
        return leagueRepository.save(league);
    }
}
