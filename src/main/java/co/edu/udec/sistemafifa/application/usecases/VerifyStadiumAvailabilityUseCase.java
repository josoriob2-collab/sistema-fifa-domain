package co.edu.udec.sistemafifa.application.usecases;

import co.edu.udec.sistemafifa.application.ports.MatchPort;

import java.time.LocalDateTime;

@SuppressWarnings("unused")
public class VerifyStadiumAvailabilityUseCase {

    private final MatchPort matchPort;

    public VerifyStadiumAvailabilityUseCase(MatchPort matchPort) {
        this.matchPort = matchPort;
    }

    public StadiumAvailabilityResult execute(String stadiumName, LocalDateTime scheduledDate) {
        if (stadiumName == null || stadiumName.isBlank()) {
            throw new IllegalArgumentException("El nombre del estadio es obligatorio");
        }

        if (scheduledDate == null) {
            throw new IllegalArgumentException("La fecha del partido es obligatoria");
        }

        boolean isAvailable = matchPort.isStadiumAvailable(stadiumName, scheduledDate);

        return new StadiumAvailabilityResult(
                stadiumName,
                scheduledDate,
                isAvailable,
                isAvailable ? "El estadio está disponible para la fecha programada" : "El estadio no está disponible en esa fecha"
        );
    }

    public record StadiumAvailabilityResult(
            String stadiumName,
            LocalDateTime scheduledDate,
            boolean available,
            String message
    ) {}
}