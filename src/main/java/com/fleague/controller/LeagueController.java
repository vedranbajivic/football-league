package com.fleague.controller;

import com.fleague.dto.LeagueDTO;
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
    public ResponseEntity<List<LeagueDTO>> getLeagues() {
        return ResponseEntity.ok(leagueService.getLeagues());
    }

    @PostMapping("/add")
    public ResponseEntity<LeagueDTO> createLeague(@RequestBody LeagueDTO leagueDTO) {
        LeagueDTO savedLeague = leagueService.addLeague(leagueDTO);
        return ResponseEntity.ok(savedLeague);
    }
}
