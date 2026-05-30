package co.edu.udec.sistemafifa.domain.enums;
@SuppressWarnings("unused")
public enum MatchRound {
    INITIAL("Ronda Inicial"),
    QUARTERFINAL("Cuartos de Final"),
    SEMIFINAL("Semifinal"),
    FINAL("Final");

    private final String displayName;

    MatchRound(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}