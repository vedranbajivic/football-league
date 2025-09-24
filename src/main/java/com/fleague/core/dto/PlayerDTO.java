package com.fleague.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDTO {
    private Long playerId;
    private String firstName;
    private String lastName;
    private Long teamId;
    private Long seasonId;
}