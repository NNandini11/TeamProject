package com.wipro.matchservice.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.wipro.matchservice.Dto.MatchDto;
import com.wipro.matchservice.entities.Match;

public interface MatchService {
	
	public Match createMatch(Match m);
	public Match getMatch(Long id);
	Page<MatchDto> getAllMatchesWithTournamentName(Pageable pageable);
	public Match updateMatch(Long id,Match m);
	public String deleteMatch(Long id,Long tournamentId);
	List<MatchDto> getAllMatchesSimple();

	

}
