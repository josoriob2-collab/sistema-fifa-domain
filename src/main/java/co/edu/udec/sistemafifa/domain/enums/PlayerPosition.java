package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum PlayerPosition {
    GOALKEEPER("Arquero"),
    DEFENDER("Defensa"),
    MIDFIELDER("Centrocampista"),
    FORWARD("Delantero");

    private final String displayName;

    PlayerPosition(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}