package com.wipro.tournamentservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.tournamentservice.entities.Tournament;
import com.wipro.tournamentservice.services.TournamentService;

@RestController
@RequestMapping("/tournaments")
public class TournamentController {
	@Autowired
	private TournamentService tserv;
	
	@PostMapping("/addTournament")
	public Tournament addingTournament(@RequestBody Tournament t) {
		return tserv.addTournament(t);
	}
	
	@GetMapping("/getTournamentById/{id}")
	public Tournament gettingTournament(@PathVariable Long id) {
		return tserv.getTournament(id);
	}
	
	@GetMapping("/getAllTournaments")
	public Page<Tournament> gettingAllTournaments(Pageable pageable){
		return tserv.getAllTournaments(pageable);	
	}
	
	@PatchMapping("/updateTournament/{id}")
	public Tournament updatingTournament( @PathVariable Long id, @RequestBody Tournament t) {
		return tserv.updateTournament(id, t);
		
	}
	
	@DeleteMapping("/deleteTournamentById/{id}")
	public String deletingTournament(@PathVariable Long id) {
		return tserv.deleteTournament(id);
	}
	
	
	

}
