package com.wipro.tournamentservice.entities;

import java.time.LocalDate;

import com.wipro.tournamentservice.enums.SportTypes;
import com.wipro.tournamentservice.enums.Status;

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
@Table(name="Tournaments")
public class Tournament {
	
	     @Id
	     @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String tournamentName;
	    private String location;
	    private LocalDate startDate;
	    private LocalDate endDate;
	    @Enumerated(EnumType.STRING)
	    private SportTypes sportType;
	    @Enumerated(EnumType.STRING)
	    private Status status; 
	    

}
