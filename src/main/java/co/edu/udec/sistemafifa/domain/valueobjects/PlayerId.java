package co.edu.udec.sistemafifa.domain.valueobjects;

import java.util.UUID;

@SuppressWarnings("unused")
public record PlayerId(UUID value) {
    public PlayerId {
        if (value == null) {
            throw new IllegalArgumentException("PlayerId no puede ser nulo");
        }
    }

    public static PlayerId generate() {
        return new PlayerId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}