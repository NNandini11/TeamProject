package com.wipro.tournamentservice.services;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.wipro.tournamentservice.entities.Tournament;

public interface TournamentService {
	
	public Tournament addTournament(Tournament t);
	public Tournament getTournament(Long id);
	public Page<Tournament> getAllTournaments(Pageable pageable);
	public Tournament  updateTournament(Long id,Tournament t);
	public String deleteTournament(Long id);
	

}
