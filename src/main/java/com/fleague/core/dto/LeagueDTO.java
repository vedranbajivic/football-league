package com.fleague.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeagueDTO {
    private Long leagueId;
    private String name;
    private String country;
    private String level;

    private List<SeasonDTO> seasons;
}

