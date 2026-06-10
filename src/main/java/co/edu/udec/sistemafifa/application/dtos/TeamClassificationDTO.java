package co.edu.udec.sistemafifa.application.dtos;

@SuppressWarnings("unused")
public record TeamClassificationDTO(
        String teamName,
        String country,
        int matches,
        int wins,
        int draws,
        int losses,
        int goalsFor,
        int goalsAgainst,
        int goalDifference,
        int points
) {}