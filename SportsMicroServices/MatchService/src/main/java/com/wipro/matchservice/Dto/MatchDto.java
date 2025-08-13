package com.wipro.matchservice.Dto;

import java.time.LocalDateTime;

import com.wipro.matchservice.enums.MatchStatus;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class MatchDto {
	    private Long id;
	    private String teamAName;
	    private String teamBName;
	    private LocalDateTime matchDate;
	    private String venue;
	    private Integer scoreTeamA;
	    private Integer scoreTeamB;
	    private MatchStatus matchStatus;
	    private String winnerTeamName;
	    private String umpire;
	    private String tournamentName;  
	}



