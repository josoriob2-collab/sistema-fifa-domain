package co.edu.udec.sistemafifa.domain.valueobjects;

@SuppressWarnings("unused")
public record GoalCount(int value) {
    public GoalCount {
        if (value < 0) {
            throw new IllegalArgumentException("GoalCount no puede ser negativo");
        }
    }

    public GoalCount increment() {
        return new GoalCount(value + 1);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}