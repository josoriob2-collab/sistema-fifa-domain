package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum CardType {
    YELLOW("Tarjeta Amarilla"),
    RED("Tarjeta Roja");

    private final String displayName;

    CardType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}