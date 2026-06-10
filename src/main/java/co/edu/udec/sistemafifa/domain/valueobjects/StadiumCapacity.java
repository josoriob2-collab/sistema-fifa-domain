package co.edu.udec.sistemafifa.domain.valueobjects;

@SuppressWarnings("unused")
public record StadiumCapacity(int value) {
    public StadiumCapacity {
        if (value <= 0) {
            throw new IllegalArgumentException("StadiumCapacity debe ser mayor a 0");
        }
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}