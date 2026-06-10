package co.edu.udec.sistemafifa.application.ports;

import co.edu.udec.sistemafifa.domain.model.Match;
import co.edu.udec.sistemafifa.domain.valueobjects.MatchId;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;
import co.edu.udec.sistemafifa.domain.enums.MatchRound;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
public interface MatchPort {

    /**
     * Obtiene un partido por su ID
     */
    Optional<Match> getMatchById(MatchId id);

    /**
     * Obtiene todos los partidos de un campeonato
     */
    List<Match> getMatchesByChampionship(ChampionshipId championshipId);

    /**
     * Obtiene partidos por ronda
     */
    List<Match> getMatchesByRound(ChampionshipId championshipId, MatchRound round);

    /**
     * Verifica disponibilidad de estadio
     */
    boolean isStadiumAvailable(String stadiumName, LocalDateTime dateTime);

    /**
     * Guarda un partido
     */
    void saveMatch(Match match);
}