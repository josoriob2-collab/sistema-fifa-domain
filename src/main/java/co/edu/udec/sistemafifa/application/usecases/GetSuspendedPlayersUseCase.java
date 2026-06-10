package co.edu.udec.sistemafifa.application.usecases;

import co.edu.udec.sistemafifa.application.dtos.SuspendedPlayerDTO;
import co.edu.udec.sistemafifa.application.ports.PlayerPort;
import co.edu.udec.sistemafifa.domain.enums.PlayerStatus;
import co.edu.udec.sistemafifa.domain.model.Player;
import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;

import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class GetSuspendedPlayersUseCase {

    private final PlayerPort playerPort;

    public GetSuspendedPlayersUseCase(PlayerPort playerPort) {
        this.playerPort = playerPort;
    }

    public List<SuspendedPlayerDTO> execute(TeamId teamId) {
        return playerPort.getPlayersByStatus(teamId, PlayerStatus.SUSPENDED)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private SuspendedPlayerDTO convertToDTO(Player player) {
        return new SuspendedPlayerDTO(
                player.getId().toString(),
                player.getName(),
                player.getNumber().value(),
                player.getPosition().name(),
                player.getYellowCards(),
                player.getYellowCards() >= 2 ? "Suspensión por tarjetas acumuladas" : "Suspensión disciplinaria"
        );
    }
}