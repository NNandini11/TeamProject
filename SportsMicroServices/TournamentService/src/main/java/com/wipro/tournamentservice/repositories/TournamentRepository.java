package com.wipro.tournamentservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.tournamentservice.entities.Tournament;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long>{

}
