package com.wipro.matchservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.wipro.matchservice.Dto.MatchDto;
import com.wipro.matchservice.entities.Match;
import com.wipro.matchservice.enums.MatchStatus;
import com.wipro.matchservice.openfeign.TeamOpenFeign;
import com.wipro.matchservice.openfeign.TournamentOpenFeign;
import com.wipro.matchservice.repositories.MatchRepository;

@Service
public class MatchServiceImpl implements MatchService {

    @Autowired
    private MatchRepository mrepo;

    @Autowired
    private TeamOpenFeign teamFeign;

    @Autowired
    private TournamentOpenFeign tournamentFeign;

    @Override
    public Match createMatch(Match m) {
        // Validate Team A and Team B names with Team Service
        try {
            teamFeign.getTeamByName(m.getTeamAName());
            teamFeign.getTeamByName(m.getTeamBName());
        } catch (Exception e) {
            throw new RuntimeException("Invalid team name provided");
        }

        return mrepo.save(m);
    }

    @Override
    public Match getMatch(Long id) {
        return mrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Match with this ID is not present"));
    }

    @Override
	public Page<MatchDto> getAllMatchesWithTournamentName(Pageable pageable) {
        Page<Match> matches = mrepo.findAll(pageable);

        return matches.map(match -> {
            MatchDto dto = new MatchDto();
            dto.setId(match.getId());
            dto.setTeamAName(match.getTeamAName());
            dto.setTeamBName(match.getTeamBName());
            dto.setScoreTeamA(match.getScoreTeamA());
            dto.setScoreTeamB(match.getScoreTeamB());
            dto.setMatchStatus(match.getMatchStatus());
            dto.setWinnerTeamName(match.getWinnerTeamName());
            dto.setVenue(match.getVenue());
            dto.setUmpire(match.getUmpire());
            dto.setTournamentName(
                tournamentFeign.gettingTournament(match.getTournamentId()).getTournamentName()
            );
            return dto;
        });
    }


    @Override
    public Match updateMatch(Long id, Match m) {
        Match exists = mrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Match with this ID is not present"));

        // Prevent updates on completed matches
        if (exists.getMatchStatus() == MatchStatus.COMPLETED) {
            throw new RuntimeException("Cannot update a completed match");
        }

        // Update scores
        if (m.getScoreTeamA() != null) exists.setScoreTeamA(m.getScoreTeamA());
        if (m.getScoreTeamB() != null) exists.setScoreTeamB(m.getScoreTeamB());

        // Update match status
        if (m.getMatchStatus() != null) {
            exists.setMatchStatus(m.getMatchStatus());

            // Decide winner automatically if match is completed
            if (m.getMatchStatus() == MatchStatus.COMPLETED) {
                if (exists.getScoreTeamA() != null && exists.getScoreTeamB() != null) {
                    if (exists.getScoreTeamA() > exists.getScoreTeamB()) {
                        exists.setWinnerTeamName(exists.getTeamAName());
                    } else if (exists.getScoreTeamB() > exists.getScoreTeamA()) {
                        exists.setWinnerTeamName(exists.getTeamBName());
                    } else {
                        exists.setWinnerTeamName("Draw");
                    }
                } else {
                    throw new RuntimeException("Scores must be set before marking match as completed");
                }
            }else if (m.getMatchStatus() == MatchStatus.CANCELLED) {
                // Reset scores and winner if match is cancelled
                exists.setScoreTeamA(0);
                exists.setScoreTeamB(0);
                exists.setWinnerTeamName(null);
            }
        }

        // Allow manual winner setting only if match not completed
        if (m.getWinnerTeamName() != null && exists.getMatchStatus() != MatchStatus.COMPLETED) {
            exists.setWinnerTeamName(m.getWinnerTeamName());
        }

        return mrepo.save(exists);
    }

    @Override
    public String deleteMatch(Long id, Long tournamentId) {
        long deletedCount = mrepo.deleteByIdAndTournamentId(id, tournamentId);
        if (deletedCount == 0) {
            throw new RuntimeException(
                    "No match found with ID " + id + " in tournament " + tournamentId);
        }
        return "Match deleted successfully!";
    }

    @Override
    public List<MatchDto> getAllMatchesSimple() {
        return getAllMatchesWithTournamentName(Pageable.unpaged()).getContent();
    }

	

}
