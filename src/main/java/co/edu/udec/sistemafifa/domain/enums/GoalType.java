package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum GoalType {
    REGULAR("Ordinario"),
    PENALTY("Penal"),
    HEADER("Cabezazo"),
    OWN_GOAL("Autogol"),
    FREE_KICK("Tiro Libre");

    private final String displayName;

    GoalType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}