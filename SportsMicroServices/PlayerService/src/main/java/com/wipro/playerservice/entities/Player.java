package com.wipro.playerservice.entities;

import com.wipro.playerservice.enums.PlayerStatus;
import com.wipro.playerservice.enums.Role;
import com.wipro.playerservice.enums.SportTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.RequiredArgsConstructor;


@Entity
@Data
@RequiredArgsConstructor
public class Player {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String playerName;
	private Boolean isCaptain;

	private Integer age;
	@Enumerated(EnumType.STRING)
	private Role role;       

	@Enumerated(EnumType.STRING)
	private SportTypes sportType;  
	
	@Enumerated(EnumType.STRING)
	private PlayerStatus playerStatus;  
	
	
	private String nationality;
	private String teamName;         // To link player with team
	private Long tournamentId;    

	

	
	

}
