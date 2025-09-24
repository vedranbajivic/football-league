package com.fleague.core.mapper;

import com.fleague.core.dto.PlayerMatchStatsDTO;
import com.fleague.core.model.Match;
import com.fleague.core.model.Player;
import com.fleague.core.model.PlayerMatchStats;
import com.fleague.core.repository.MatchRepository;
import com.fleague.core.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PlayerMatchStatsMapper {
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerMatchStatsMapper(MatchRepository matchRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
    }

    public PlayerMatchStatsDTO toDTO(PlayerMatchStats stats) {
        if (stats == null) return null;

        PlayerMatchStatsDTO dto = new PlayerMatchStatsDTO();
        dto.setId(stats.getId());
        dto.setPlayerId(stats.getPlayer().getPlayerId());
        dto.setMatchId(stats.getMatch().getMatchId());
        dto.setStarter(stats.isStarter());
        dto.setMinutesPlayed(stats.getMinutesPlayed());
        dto.setGoals(stats.getGoals());
        dto.setAssists(stats.getAssists());
        dto.setYellowCards(stats.getYellowCards());
        dto.setRedCards(stats.getRedCards());

        return dto;
    }

    public PlayerMatchStats toEntity(PlayerMatchStatsDTO dto) {
        if (dto == null) return null;

        PlayerMatchStats stats = new PlayerMatchStats();
        stats.setId(dto.getId());
        //TODO player i match se postavljaju kasnije u servisu
        stats.setStarter(dto.isStarter());
        stats.setMinutesPlayed(dto.getMinutesPlayed());
        stats.setGoals(dto.getGoals());
        stats.setAssists(dto.getAssists());
        stats.setYellowCards(dto.getYellowCards());
        stats.setRedCards(dto.getRedCards());

        if (dto.getPlayerId() != null) {
            Player player = playerRepository.findById(dto.getPlayerId())
                    .orElseThrow(() -> new RuntimeException("Player not found with id " + dto.getPlayerId()));
            stats.setPlayer(player);
        }

        if (dto.getMatchId() != null) {
            Match Match = matchRepository.findById(dto.getMatchId())
                    .orElseThrow(() -> new RuntimeException("Match not found with id " + dto.getMatchId()));
            stats.setMatch(Match);
        }

        return stats;
    }
}
