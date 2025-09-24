package com.fleague.core.repository;

import com.fleague.core.model.PlayerMatchStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerMatchStatsRepository extends JpaRepository<PlayerMatchStats, Long> {
}
