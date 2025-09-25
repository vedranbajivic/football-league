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

    @PostMapping
    public ResponseEntity<LeagueDTO> addLeague(@RequestBody LeagueDTO leagueDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leagueService.addLeague(leagueDTO));
    }

    @PostMapping("/batch")
    public ResponseEntity<List<LeagueDTO>> addLeagues(@RequestBody List<LeagueDTO> leaguesDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leagueService.addLeagues(leaguesDTO));
    }

    @GetMapping
    public ResponseEntity<List<LeagueDTO>> getLeagues() {
        return ResponseEntity.ok(leagueService.getAllLeagues());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeagueDTO> getLeagueById(@PathVariable Long id) {
        return ResponseEntity.ok(leagueService.getLeagueById(id));
    }

    @PutMapping
    public ResponseEntity<LeagueDTO> updateLeague(@RequestBody LeagueDTO dto) {
        return ResponseEntity.ok(leagueService.updateLeague(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLeague(@PathVariable Long id) {
        boolean deleted = leagueService.deleteLeague(id);
        if (deleted) {
            return ResponseEntity.ok("League with ID " + id + " deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("League with ID " + id + " not found.");
        }
    }

    @DeleteMapping("/batch")
    public ResponseEntity<String> deleteLeagues(@RequestBody List<Long> ids) {
        List<Long> deletedIds = leagueService.deleteLeagues(ids);
        if(deletedIds.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("League with IDs " + ids + " not found.");
        }else{
            return ResponseEntity.ok("Leagues with IDs " + deletedIds + " deleted successfully.");
        }
    }
}
