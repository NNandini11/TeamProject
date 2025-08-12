package com.wipro.teamservice.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.teamservice.dto.TournamentDto;


@FeignClient(name="tournament-service" ,path="tournaments")
public interface TournamentOpenFeign {

	@GetMapping("/getTournamentById/{id}")
	public TournamentDto gettingTournament(@PathVariable Long id);
		
	

}
