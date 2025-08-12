package com.wipro.playerservice.dto;

import com.wipro.playerservice.enums.PlayerStatus;
import com.wipro.playerservice.enums.Role;
import com.wipro.playerservice.enums.SportTypes;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class PlayerDetailsDto {
	private String playerName;
    private Integer age;
    private Role role;
    private SportTypes sportType;
    private PlayerStatus playerStatus;
    private String nationality;

    private String teamName;
    private String tournamentName;

	   
}
