package co.edu.udec.sistemafifa.domain.valueobjects;

import java.util.UUID;

public record ChampionshipId(UUID value) {
    public ChampionshipId {
        if (value == null) {
            throw new IllegalArgumentException("ChampionshipId no puede ser nulo");
        }
    }

    public static ChampionshipId generate() {
        return new ChampionshipId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}