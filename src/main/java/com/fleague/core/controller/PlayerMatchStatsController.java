package com.fleague.core.controller;

import com.fleague.core.dto.PlayerMatchStatsDTO;
import com.fleague.core.service.PlayerMatchStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/playerMatchStats")
@RequiredArgsConstructor
public class PlayerMatchStatsController {
    private final PlayerMatchStatsService playerMatchStatsService;

    @PostMapping("/add")
    public ResponseEntity<PlayerMatchStatsDTO> addPlayerStats(@RequestBody PlayerMatchStatsDTO statsDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playerMatchStatsService.addPlayerMatchStats(statsDTO));
    }

    @PostMapping("/addMany")
    public ResponseEntity<List<PlayerMatchStatsDTO>> addPlayerStatsBulk(@RequestBody List<PlayerMatchStatsDTO> statsDTOs) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playerMatchStatsService.addPlayersMatchStats(statsDTOs));
    }

    @GetMapping
    public ResponseEntity<List<PlayerMatchStatsDTO>> getStats() {
        return ResponseEntity.ok(playerMatchStatsService.getAllStats());
    }
}
