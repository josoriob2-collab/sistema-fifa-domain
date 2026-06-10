package co.edu.udec.sistemafifa.application.ports;

import co.edu.udec.sistemafifa.domain.model.Team;
import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
public interface TeamPort {

    /**
     * Obtiene un equipo por su ID
     */
    Optional<Team> getTeamById(TeamId id);

    /**
     * Obtiene todos los equipos de un campeonato
     */
    List<Team> getTeamsByChampionship(ChampionshipId championshipId);

    /**
     * Guarda un equipo
     */
    void saveTeam(Team team);
}