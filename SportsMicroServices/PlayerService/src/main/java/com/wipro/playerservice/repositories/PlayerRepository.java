package com.wipro.playerservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.playerservice.entities.Player;
import com.wipro.playerservice.enums.PlayerStatus;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
	
	// Delete players by their PlayerStatus
	  void deleteByPlayerStatus(PlayerStatus status);
	  // Count players by their PlayerStatus
	  long countByPlayerStatus(PlayerStatus status);

}
