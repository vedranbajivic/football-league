package com.fleague.core.controller;

import com.fleague.core.dto.SeasonDTO;
import com.fleague.core.service.SeasonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/seasons")
@RequiredArgsConstructor
public class SeasonController {
    private final SeasonService seasonService;

    @PostMapping("/add")
    public ResponseEntity<SeasonDTO> addSeason(@RequestBody SeasonDTO seasonDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(seasonService.addSeason(seasonDTO));
    }

    @PostMapping("/addMany")
    public ResponseEntity<List<SeasonDTO>> addSeasons(@RequestBody List<SeasonDTO> seasonDTOs) {
        return ResponseEntity.status(HttpStatus.CREATED).body(seasonService.addSeasons(seasonDTOs));
    }

    @GetMapping
    public ResponseEntity<List<SeasonDTO>> getSeasons() {
        return ResponseEntity.ok(seasonService.getAllSeasons());
    }
}
