package com.wipro.teamservice.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.teamservice.entities.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
	
// Here already we have tournamentId in database, so we are fetching teams based on that
List<Team> findByTournamentId(Long tournamentId);

//Getting TeamName from DataBase
Optional<Team> findByTeamName(String teamName);



}
