package co.edu.udec.sistemafifa.application.usecases;

import co.edu.udec.sistemafifa.application.dtos.PlayerStatsDTO;
import co.edu.udec.sistemafifa.application.ports.PlayerPort;
import co.edu.udec.sistemafifa.domain.model.Player;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerId;

@SuppressWarnings("unused")
public class GetPlayerStatsUseCase {

    private final PlayerPort playerPort;

    public GetPlayerStatsUseCase(PlayerPort playerPort) {
        this.playerPort = playerPort;
    }

    public PlayerStatsDTO execute(PlayerId playerId) {
        Player player = playerPort.getPlayerById(playerId)
                .orElseThrow(() -> new IllegalArgumentException("Jugador no encontrado"));

        return new PlayerStatsDTO(
                player.getId().toString(),
                player.getName(),
                player.getNumber().value(),
                player.getPosition().getDisplayName(),
                player.getStatus().getDisplayName(),
                player.getGoals(),
                player.getAssists(),
                player.getYellowCards(),
                "Team Name" // En producción, obtendrías esto del repositorio
        );
    }
}