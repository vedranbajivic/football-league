package com.fleague.core.mapper;

import com.fleague.core.dto.LeagueDTO;
import com.fleague.core.dto.SeasonDTO;
import com.fleague.core.model.League;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class LeagueMapper {
    private final SeasonMapper seasonMapper;

    @Autowired
    public LeagueMapper(SeasonMapper seasonMapper) {
        this.seasonMapper = seasonMapper;
    }

    public LeagueDTO toDTO(League league) {
        if (league == null) return null;

        List<SeasonDTO> seasons = (league.getSeasons() != null)
                ? league.getSeasons().stream().map(seasonMapper::toDTO).collect(Collectors.toList())
                : Collections.emptyList();

        LeagueDTO dto = new LeagueDTO();
        dto.setLeagueId(league.getLeagueId());
        dto.setName(league.getName());
        dto.setCountry(league.getCountry());
        dto.setLevel(league.getLevel());
        dto.setSeasons(seasons);
        return dto;
    }

    public League toEntity(LeagueDTO dto) {
        if (dto == null) return null;

        League league = new League();
        league.setLeagueId(dto.getLeagueId());
        league.setName(dto.getName());
        league.setCountry(dto.getCountry());
        league.setLevel(dto.getLevel());

        if (dto.getSeasons() != null) {
            league.setSeasons(dto.getSeasons().stream().map(seasonMapper::toEntity).collect(Collectors.toList()));
        }

        return league;
    }
}
