package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum MatchStatus {
    SCHEDULED("Programado"),
    IN_PROGRESS("En Curso"),
    FINISHED("Finalizado"),
    SUSPENDED("Suspendido");

    private final String displayName;

    MatchStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}