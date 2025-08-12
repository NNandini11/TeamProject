package com.wipro.tournamentservice.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.wipro.tournamentservice.entities.Tournament;
import com.wipro.tournamentservice.repositories.TournamentRepository;

@Service
public class TournamentServiceImpl implements TournamentService{
	
	@Autowired
	private TournamentRepository trepo;

	@Override
	public Tournament addTournament(Tournament t) {
		return trepo.save(t);
	}

	@Override
	public Tournament getTournament(Long id) {
		return trepo.findById(id).orElseThrow(()->new RuntimeException("Tournament Not Found"));
	}

	@Override
	public Page<Tournament> getAllTournaments(Pageable pageable) {
		return trepo.findAll(pageable) ;
	}

	@Override
	public Tournament updateTournament(Long id, Tournament t) {
		Tournament exists=trepo.findById(id).orElseThrow(()->new RuntimeException("Tournament Not Found"));
     // If weather issues like rain or other problems occur, 
	// we update the tournament’s location and its start and end dates accordingly.

		if(t.getLocation()!=null) {
			exists.setLocation(t.getLocation());	
		}
		if(t.getStartDate()!=null) {
			exists.setStartDate(t.getStartDate());
		}
		if(t.getEndDate()!=null) {
			exists.setEndDate(t.getEndDate());
		}
		
		return trepo.save(exists);
	}

	@Override
	public String deleteTournament(Long id) {
	    trepo.deleteById(id);
		return "Tournament is Deleted Successfully !!";
	}

}
