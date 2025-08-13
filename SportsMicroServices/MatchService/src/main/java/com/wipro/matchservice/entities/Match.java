package com.wipro.matchservice.entities;

import java.time.LocalDateTime;

import com.wipro.matchservice.enums.MatchStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@Table(name = "Matches")
public class Match {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private Long tournamentId;     // link to Tournament
	    private String teamAName;
	    private String teamBName;

	    private LocalDateTime matchDate;
	    private String venue;

	    private Integer scoreTeamA;
	    private Integer scoreTeamB;

	    @Enumerated(EnumType.STRING)
	    private MatchStatus matchStatus;

	    private String winnerTeamName;

	    private String umpire;

	   
	}



