package com.fleague.core.controller;

import com.fleague.core.dto.TeamDTO;
import com.fleague.core.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/teams")
@RequiredArgsConstructor
public class TeamController {
    private final TeamService teamService;

    @PostMapping("/add")
    public ResponseEntity<TeamDTO> addTeam(@RequestBody TeamDTO teamDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.addTeam(teamDTO));
    }

    @PostMapping("/addMany")
    public ResponseEntity<List<TeamDTO>> addTeams(@RequestBody List<TeamDTO> teamDTOs) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.addTeams(teamDTOs));
    }

    @GetMapping
    public ResponseEntity<List<TeamDTO>> getTeams() {
        return ResponseEntity.ok(teamService.getAllTeams());
    }
}