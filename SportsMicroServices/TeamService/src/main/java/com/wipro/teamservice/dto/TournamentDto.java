package com.wipro.teamservice.dto;

import com.wipro.teamservice.enums.SportTypes;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class TournamentDto {
	    private Long id;
	    private String tournamentName;   
	    private SportTypes sportType;
	    private String startDate;
	    private String endDate;
}
