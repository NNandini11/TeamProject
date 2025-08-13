package com.wipro.matchservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.matchservice.entities.Match;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
	Long deleteByIdAndTournamentId(Long id, Long tournamentId);


}
