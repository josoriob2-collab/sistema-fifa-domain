package co.edu.udec.sistemafifa.domain.valueobjects;

import java.util.UUID;

@SuppressWarnings("unused")
public record MatchId(UUID value) {
    public MatchId {
        if (value == null) {
            throw new IllegalArgumentException("MatchId no puede ser nulo");
        }
    }

    public static MatchId generate() {
        return new MatchId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}