package com.wipro.matchservice.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wipro.matchservice.Dto.TeamDto;


@FeignClient(name="team-service", path="/teams")
public interface TeamOpenFeign {

	@GetMapping("/getTeamByTeamName/{teamName}")
	public TeamDto getTeamByName(@PathVariable String teamName);

}
