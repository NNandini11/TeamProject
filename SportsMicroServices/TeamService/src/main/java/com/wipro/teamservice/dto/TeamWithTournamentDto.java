package com.wipro.teamservice.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class TeamWithTournamentDto {
	private Long   teamId;
    private String teamName;
    private String city;
    private String coachName;
    private String homeGround;
    private TournamentDto tournament;
    

}
