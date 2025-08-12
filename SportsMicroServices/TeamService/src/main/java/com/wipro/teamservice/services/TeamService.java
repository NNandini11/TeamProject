package com.wipro.teamservice.services;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.wipro.teamservice.dto.TeamWithTournamentDto;
import com.wipro.teamservice.entities.Team;

public interface TeamService {
        public Team addTeam(Team team);
        public Team getTeam(String teamName);
        public Page<Team> getAllTeams(Pageable pageable);
        public Team updateTeam(Long id,Team team);
        public String deleteTeam(Long id);
        public TeamWithTournamentDto getTeamWithTournament(Long id);
        public List<Team> getTeamsByTournamentId(Long tournamentId);
        
	
	
}
