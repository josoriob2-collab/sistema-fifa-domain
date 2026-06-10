package co.edu.udec.sistemafifa.application.dtos;

import java.time.LocalDateTime;

@SuppressWarnings("unused")
public record MatchDTO(
        String matchId,
        String homeTeam,
        String awayTeam,
        String round,
        LocalDateTime scheduledDate,
        String stadium,
        String refereeChief,
        int homeTeamGoals,
        int awayTeamGoals,
        String status
) {}