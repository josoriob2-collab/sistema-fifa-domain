package co.edu.udec.sistemafifa.domain.valueobjects;

import java.util.UUID;

@SuppressWarnings("unused")
public record TeamId(UUID value) {
    public TeamId {
        if (value == null) {
            throw new IllegalArgumentException("TeamId no puede ser nulo");
        }
    }

    public static TeamId generate() {
        return new TeamId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}