package com.wipro.playerservice.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.playerservice.dto.PlayerDetailsDto;


@FeignClient(name="team-service",path="/teams")
public interface TeamOpenFeign {
	@GetMapping("/getTeamByTeamName/{teamName}")
	public PlayerDetailsDto getTeam(@PathVariable String teamName) ;
}

	


