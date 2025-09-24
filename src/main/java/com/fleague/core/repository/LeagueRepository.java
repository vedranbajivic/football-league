package com.fleague.core.repository;

import com.fleague.core.model.League;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeagueRepository extends JpaRepository<League,Long> {

}