package com.wipro.playerservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.wipro.playerservice.dto.PlayerDetailsDto;
import com.wipro.playerservice.dto.TeamDto;
import com.wipro.playerservice.dto.TournamentDto;
import com.wipro.playerservice.entities.Player;
import com.wipro.playerservice.enums.PlayerStatus;
import com.wipro.playerservice.openfeign.TeamOpenFeign;
import com.wipro.playerservice.openfeign.TournamentOpenFeign;
import com.wipro.playerservice.repositories.PlayerRepository;

@Service
public class PlayerServiceImpl implements PlayerService{
	
	@Autowired
	private PlayerRepository prepo;
	
	@Autowired
	private TeamOpenFeign teamfeign;
	
	@Autowired
	private TournamentOpenFeign  tournamentfeign;
	

	@Override
	public Player addPlayer(Player p) {
		return prepo.save(p);
	}

	@Override
	public Player getPlayer(Long id) {
	return prepo.findById(id).orElseThrow(()-> new RuntimeException("Player Not found with this id"+id));
	}

	@Override
	public Page<Player> getAllPlayers(Pageable pageable) {
		return prepo.findAll(pageable);
	}

	public Player updatePlayer(Long id, Player p) {
	    Player exists = prepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Player Not found with id: " + id));

	    if (p.getPlayerName() != null) {
	        exists.setPlayerName(p.getPlayerName());
	    }
	    if (p.getAge()!= null) {
	        exists.setAge(p.getAge());
	    }
	    if (p.getRole() != null) {
	        exists.setRole(p.getRole());
	    }
	    if (p.getPlayerStatus() != null) {
	        exists.setPlayerStatus(p.getPlayerStatus());
	    }
	    if (p.getNationality() != null) {
	        exists.setNationality(p.getNationality());
	    }

	    return prepo.save(exists);
	}
	// Deletes all players with the given PlayerStatus (Injured, Benched)
	@Override
	public String deletePlayer(PlayerStatus playerStatus) {
	    long count = prepo.countByPlayerStatus(playerStatus);
	    if (count == 0) {
	        return "No players found with status " + playerStatus;
	    }
	    prepo.deleteByPlayerStatus(playerStatus);
	    return count + " player(s) with status " + playerStatus + " deleted successfully";
	}

	@Override
	public PlayerDetailsDto getPlayerInfo(Long id) {
		
		//First we are getting player id
		   Player existedPlayer = prepo.findById(id)
		           .orElseThrow(() -> new RuntimeException("Player Not found with id: " + id));
		   
	   //second we are getting Team service details through team openfeign and storing that details in Teamdto
		   TeamDto teamdto=teamfeign.getTeamByName(existedPlayer.getTeamName());
		   
	  //third we are getting tournment service details through tournamentopenfeign and storing that details in TournamentDto
		   TournamentDto tournamentdto=tournamentfeign.gettingTournament(existedPlayer.getTournamentId());
		   
		   
	  // here we are setting details what we want
		   PlayerDetailsDto details = new PlayerDetailsDto();
		    details.setPlayerName(existedPlayer.getPlayerName());
		    details.setAge(existedPlayer.getAge());
		    details.setRole(existedPlayer.getRole());
		    details.setSportType(existedPlayer.getSportType());
		    details.setPlayerStatus(existedPlayer.getPlayerStatus());
		    details.setNationality(existedPlayer.getNationality());
		    details.setTeamName(teamdto.getTeamName());
		    details.setTournamentName(tournamentdto.getTournamentName());

		    return details;
		
	}



}
