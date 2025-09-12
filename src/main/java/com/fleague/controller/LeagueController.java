package com.fleague.controller;

import com.fleague.model.League;
import com.fleague.service.LeagueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/leagues")
public class LeagueController {
    private final LeagueService leagueService;

    @Autowired
    public LeagueController(LeagueService leagueService){
        this.leagueService = leagueService;
    }

    @GetMapping("/all")
    public List<League> getLeagues(){
        return leagueService.getLeagues();
    }

    @PostMapping("/add")
    public ResponseEntity<League> createLeague(@RequestBody League league) {
        League savedLeague = leagueService.addLeague(league);
        return ResponseEntity.ok(savedLeague);
    }
}
