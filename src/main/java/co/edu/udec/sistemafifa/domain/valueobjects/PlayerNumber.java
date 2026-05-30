package co.edu.udec.sistemafifa.domain.valueobjects;

public record PlayerNumber(int value) {
    public PlayerNumber {
        if (value < 1 || value > 99) {
            throw new IllegalArgumentException("PlayerNumber debe estar entre 1 y 99");
        }
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}