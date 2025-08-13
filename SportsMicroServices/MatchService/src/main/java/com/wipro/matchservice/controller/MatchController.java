package com.wipro.matchservice.controller;

import java.util.List;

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

import com.wipro.matchservice.Dto.MatchDto;
import com.wipro.matchservice.entities.Match;
import com.wipro.matchservice.services.MatchService;

@RestController
@RequestMapping("/matches")
public class MatchController {
	@Autowired
	private MatchService mserv;
	
	@PostMapping("/createMatch")
	public Match creatingMatch(@RequestBody Match m) {
		return mserv.createMatch(m);
		
	}
	
	@GetMapping("/getMatchById/{id}")
	public Match gettingMatch(@PathVariable Long id) {
		return mserv.getMatch(id);
	}
	
	@GetMapping("/getAllMatches")
	public Page<MatchDto> gettingAllMatches(Pageable pageable){
		return mserv.getAllMatchesWithTournamentName(pageable);
	}
	
	@PatchMapping("/updateMatchById/{id}")
	public Match updateMatch(@PathVariable Long id, @RequestBody Match m) {
		return mserv.updateMatch(id, m);
	}
	//Delete a match only if its tournament ID does NOT match the correct tournament 
	@DeleteMapping("/deleteBy/{id}/{tournamentId}")
	public String deleteMatch(@PathVariable Long id,@PathVariable Long tournamentId) {
		return mserv.deleteMatch(id, tournamentId);
		
	}
	@GetMapping("/matches/all")
	//Pageable.unpaged() fetches all matches without pagination and .getContent() converts the Page into a List
	public List<MatchDto> getAllMatchesSimple() {
	    return mserv.getAllMatchesWithTournamentName(Pageable.unpaged()).getContent();
	}

	
	
	

}
