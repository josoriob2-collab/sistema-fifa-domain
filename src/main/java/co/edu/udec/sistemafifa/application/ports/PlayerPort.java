package co.edu.udec.sistemafifa.application.ports;

import co.edu.udec.sistemafifa.domain.model.Player;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerId;
import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;
import co.edu.udec.sistemafifa.domain.enums.PlayerStatus;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
public interface PlayerPort {

    /**
     * Obtiene un jugador por su ID
     */
    Optional<Player> getPlayerById(PlayerId id);

    /**
     * Obtiene todos los jugadores de un equipo
     */
    List<Player> getPlayersByTeam(TeamId teamId);

    /**
     * Obtiene jugadores por estado
     */
    List<Player> getPlayersByStatus(TeamId teamId, PlayerStatus status);

    /**
     * Guarda un jugador
     */
    void savePlayer(Player player);
}