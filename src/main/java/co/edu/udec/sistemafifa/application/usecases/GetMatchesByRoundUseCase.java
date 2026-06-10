package co.edu.udec.sistemafifa.application.usecases;

import co.edu.udec.sistemafifa.application.dtos.MatchDTO;
import co.edu.udec.sistemafifa.application.ports.MatchPort;
import co.edu.udec.sistemafifa.domain.model.Match;
import co.edu.udec.sistemafifa.domain.enums.MatchRound;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class GetMatchesByRoundUseCase {

    private final MatchPort matchPort;

    public GetMatchesByRoundUseCase(MatchPort matchPort) {
        this.matchPort = matchPort;
    }

    public List<MatchDTO> execute(ChampionshipId championshipId, MatchRound round) {
        if (round == null) {
            throw new IllegalArgumentException("La ronda no puede ser nula");
        }

        return matchPort.getMatchesByRound(championshipId, round)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private MatchDTO convertToDTO(Match match) {
        return new MatchDTO(
                match.getId().toString(),
                match.getHomeTeam().getName(),
                match.getAwayTeam().getName(),
                match.getRound().getDisplayName(),
                match.getScheduledDate(),
                match.getStadium(),
                match.getRefereeChief(),
                match.getHomeTeamGoals(),
                match.getAwayTeamGoals(),
                match.getStatus().getDisplayName()
        );
    }
}