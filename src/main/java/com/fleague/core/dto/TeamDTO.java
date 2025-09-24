package com.fleague.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamDTO {
    private Long teamId;
    private String name;
    private String city;
    private String stadium;
    private Long seasonId;

    private List<PlayerDTO> players;
}