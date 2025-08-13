package com.wipro.playerservice.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.wipro.playerservice.dto.PlayerDetailsDto;
import com.wipro.playerservice.entities.Player;
import com.wipro.playerservice.enums.PlayerStatus;

public interface PlayerService {

	public Player addPlayer(Player p);
	public Player getPlayer(Long id);
	public Page<Player> getAllPlayers(Pageable pageable);
	public Player updatePlayer(Long id,Player p);
	public String deletePlayer(PlayerStatus playerStatus);
	public PlayerDetailsDto getPlayerInfo(Long id);
}
