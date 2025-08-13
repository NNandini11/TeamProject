package com.wipro.playerservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.playerservice.dto.PlayerDetailsDto;
import com.wipro.playerservice.entities.Player;
import com.wipro.playerservice.enums.PlayerStatus;
import com.wipro.playerservice.services.PlayerService;

@RestController
@RequestMapping("/players")
public class PlayerController {
	
	 @Autowired
	 private PlayerService pserv;
	
	 @PostMapping("/addPlayer")
	public Player addingPlayer( @RequestBody Player p) {
		return pserv.addPlayer(p);	
	}
	
	 @GetMapping("/getPlayerById/{id}")
	public Player gettingPlayer(@PathVariable Long id) {
		return pserv.getPlayer(id);
	}
	 
	 @GetMapping("/getAllPlayers")
	 public Page<Player> gettingAllPlayers(Pageable pageable){
		 return pserv.getAllPlayers(pageable);
	 }
	
	 @PatchMapping("/updatePlayerById/{id}")
	 public Player updatingPlayer(@PathVariable Long id, @RequestBody Player p) {
		return pserv.updatePlayer(id, p);
		 
	 }
	 
	 @DeleteMapping("/deletePlayerByStatus/{playerStatus}")
	 public String deletingPlayer(@PathVariable PlayerStatus playerStatus) {
		return pserv.deletePlayer(playerStatus);
		 
	 }
	 @GetMapping("/playerInfo/{id}")
	public PlayerDetailsDto gettingPlayerInfo(@PathVariable Long id) {
		 return pserv.getPlayerInfo(id);
		
	}


}
