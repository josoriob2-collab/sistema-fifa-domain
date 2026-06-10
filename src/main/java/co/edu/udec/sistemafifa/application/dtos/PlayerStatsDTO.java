package co.edu.udec.sistemafifa.application.dtos;

@SuppressWarnings("unused")
public record PlayerStatsDTO(
        String playerId,
        String playerName,
        int number,
        String position,
        String status,
        int goals,
        int assists,
        int yellowCards,
        String teamName
) {}