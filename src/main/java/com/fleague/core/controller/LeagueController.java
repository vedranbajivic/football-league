package com.fleague.core.controller;

import com.fleague.core.dto.LeagueDTO;
import com.fleague.core.service.LeagueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/leagues")
@RequiredArgsConstructor
public class LeagueController {
    private final LeagueService leagueService;

    @PostMapping("/add")
    public ResponseEntity<LeagueDTO> addLeague(@RequestBody LeagueDTO leagueDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leagueService.addLeague(leagueDTO));
    }

    @PostMapping("/addMany")
    public ResponseEntity<List<LeagueDTO>> addLeagues(@RequestBody List<LeagueDTO> leaguesDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leagueService.addLeagues(leaguesDTO));
    }

    @GetMapping
    public ResponseEntity<List<LeagueDTO>> getLeagues() {
        return ResponseEntity.ok(leagueService.getAllLeagues());
    }
}
