package com.wipro.teamservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;



@Data
@RequiredArgsConstructor
@Entity
@Table(name="teams")
public class Team {
	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String teamName;       
	    private String city;       
	    private String coachName;  
	    private String homeGround;  
	    private Long tournamentId; 

}
