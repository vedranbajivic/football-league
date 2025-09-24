package com.fleague.core.controller;

import com.fleague.core.dto.MatchDTO;
import com.fleague.core.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/matches")
@RequiredArgsConstructor
public class MatchController {
    private final MatchService matchService;

    @PostMapping("/add")
    public ResponseEntity<MatchDTO> addMatch(@RequestBody MatchDTO matchDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matchService.addMatch(matchDTO));
    }

    @PostMapping("/addMany")
    public ResponseEntity<List<MatchDTO>> addMatches(@RequestBody List<MatchDTO> matchesDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matchService.addMatches(matchesDto));
    }

    @GetMapping
    public ResponseEntity<List<MatchDTO>> getMatches() {
        return ResponseEntity.ok(matchService.getAllMatches());
    }
}
