package com.wipro.teamservice.controller;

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

import com.wipro.teamservice.dto.TeamWithTournamentDto;
import com.wipro.teamservice.entities.Team;
import com.wipro.teamservice.services.TeamService;

@RestController
@RequestMapping("/teams")
public class TeamController {
	
	
	@Autowired
	private TeamService teamserv;
	
	@PostMapping("/addTeam")
	public Team addingTeam(@RequestBody Team team) {
		return teamserv.addTeam(team) ;
		
	}
	
	@GetMapping("/getTeamByTeamName/{teamName}")
	public Team getTeam(@PathVariable String teamName) {
		return teamserv.getTeam(teamName);
	}
	
	@GetMapping("/getAllTeams")
	public Page<Team> gettingAllTeams(Pageable pageable){
		return teamserv.getAllTeams(pageable);
		
	}
	
	@PatchMapping("/updateTeamById/{id}")
	public Team updatingTeam(@PathVariable Long id, @RequestBody Team team) {
		return teamserv.updateTeam(id, team);
		
	}
	
	@DeleteMapping("/deleteTeamById/{id}")
	public String deletingTeam(@PathVariable Long id) {
		return teamserv.deleteTeam(id);
	}

	@GetMapping("/TeamWithTournament/{id}")
	public TeamWithTournamentDto gettingTeamWithTournamentDetails(@PathVariable Long id) {
		return teamserv.getTeamWithTournament(id);
	}
	
	@GetMapping("/AllTeamsUnderTournament/{tournamentId}")
	public List<Team> gettingAllTeamsInOneTournament(@PathVariable Long tournamentId){
		return teamserv.getTeamsByTournamentId(tournamentId);
		
	}
	
}
