package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum PlayerStatus {
    ACTIVE("Activo"),
    INJURED("Lesionado"),
    SUSPENDED("Suspendido");

    private final String displayName;

    PlayerStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}