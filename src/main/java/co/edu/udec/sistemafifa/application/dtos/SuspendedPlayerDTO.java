package co.edu.udec.sistemafifa.application.dtos;

@SuppressWarnings("unused")
public record SuspendedPlayerDTO(
        String playerId,
        String playerName,
        int number,
        String position,
        int yellowCards,
        String reason
) {}