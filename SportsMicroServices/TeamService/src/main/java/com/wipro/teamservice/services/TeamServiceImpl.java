package com.wipro.teamservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.wipro.teamservice.dto.TeamWithTournamentDto;
import com.wipro.teamservice.dto.TournamentDto;
import com.wipro.teamservice.entities.Team;
import com.wipro.teamservice.openfeign.TournamentOpenFeign;
import com.wipro.teamservice.repositories.TeamRepository;

@Service
public class TeamServiceImpl implements TeamService {
	
	@Autowired
	private TeamRepository teamrepo;
	
	@Autowired
	private TournamentOpenFeign teamfeign;

	@Override
	public Team addTeam(Team team) {
		return teamrepo.save(team);
	}

	@Override
	public Team getTeam(String teamName) {
		return teamrepo.findByTeamName(teamName).orElseThrow(() ->new RuntimeException("Team With this id not Present "+teamName));
	}

	@Override
	public Page<Team> getAllTeams(Pageable pageable) {
		return teamrepo.findAll(pageable);
	}

	@Override
	public Team updateTeam(Long id, Team team) {
		Team exists=teamrepo.findById(id).orElseThrow(() ->new RuntimeException("Team With this id not Present "+id));
		if(team.getTeamName()!=null) {
			exists.setTeamName(team.getTeamName());
		}
		if(team.getCoachName()!=null) {
			exists.setCoachName(team.getCoachName());
		}
		if(team.getCity()!=null) {
			exists.setCity(team.getCity());
		}
		if(team.getHomeGround()!=null) {
			exists.setHomeGround(team.getHomeGround());
		}
		return teamrepo.save(exists);
	}

	@Override
	public String deleteTeam(Long id) {
	    teamrepo.findById(id)
	        .orElseThrow(() -> new RuntimeException("Team With this id not Present: " + id));
	    teamrepo.deleteById(id);
	    return "Team is Deleted Successfully";
	}

	@Override
	public TeamWithTournamentDto getTeamWithTournament(Long id) {
	    // 1. Get Team entity by ID
	    Team team = teamrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Team with id " + id + " not found"));

	    // 2. Get Tournament details using Feign client
	    TournamentDto tournament = teamfeign.gettingTournament(team.getTournamentId());

	    // 3. Combine into DTO
	    TeamWithTournamentDto response = new TeamWithTournamentDto();
	    response.setTeamId(team.getId());
	    response.setTeamName(team.getTeamName());
	    response.setCity(team.getCity());
	    response.setCoachName(team.getCoachName());
	    response.setHomeGround(team.getHomeGround());
	    response.setTournament(tournament); 

	    return response;
	}

	//we are getting Multiple teams with single Tournament based on TournamentId
	@Override
	public List<Team> getTeamsByTournamentId(Long tournamentId) {
		return teamrepo.findByTournamentId(tournamentId);
	}

}


