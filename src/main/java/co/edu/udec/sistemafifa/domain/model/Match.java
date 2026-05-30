package co.edu.udec.sistemafifa.domain.model;

import co.edu.udec.sistemafifa.domain.enums.MatchRound;
import co.edu.udec.sistemafifa.domain.enums.MatchStatus;
import co.edu.udec.sistemafifa.domain.valueobjects.MatchId;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("unused")
public class Match {
    private final MatchId id;
    private final Team homeTeam;
    private final Team awayTeam;
    private MatchStatus status;
    private final MatchRound round;
    private final LocalDateTime scheduledDate;
    private final String stadium;
    private final String refereeChief;
    private int homeTeamGoals;
    private int awayTeamGoals;
    private final List<String> events;

    public Match(MatchId id, Team homeTeam, Team awayTeam, MatchRound round,
                 LocalDateTime scheduledDate, String stadium, String refereeChief) {
        if (id == null) {
            throw new IllegalArgumentException("MatchId no puede ser nulo");
        }
        if (homeTeam == null || awayTeam == null) {
            throw new IllegalArgumentException("Los equipos no pueden ser nulos");
        }
        if (homeTeam.getId().equals(awayTeam.getId())) {
            throw new IllegalArgumentException("Un equipo no puede jugar contra sí mismo");
        }
        if (round == null) {
            throw new IllegalArgumentException("La ronda es obligatoria");
        }
        if (scheduledDate == null) {
            throw new IllegalArgumentException("La fecha del partido es obligatoria");
        }
        if (stadium == null || stadium.isBlank()) {
            throw new IllegalArgumentException("El estadio es obligatorio");
        }
        if (refereeChief == null || refereeChief.isBlank()) {
            throw new IllegalArgumentException("El árbitro es obligatorio");
        }

        this.id = id;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.status = MatchStatus.SCHEDULED;
        this.round = round;
        this.scheduledDate = scheduledDate;
        this.stadium = stadium;
        this.refereeChief = refereeChief;
        this.homeTeamGoals = 0;
        this.awayTeamGoals = 0;
        this.events = new ArrayList<>();
    }

    public void startMatch() {
        if (status != MatchStatus.SCHEDULED) {
            throw new IllegalArgumentException("El partido ya ha comenzado o finalizado");
        }
        this.status = MatchStatus.IN_PROGRESS;
        this.events.add("Partido iniciado");
    }

    public void recordGoal(Team scoringTeam, String playerName) {
        if (status != MatchStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("Solo se pueden registrar goles en un partido en curso");
        }
        if (isTeamInMatch(scoringTeam)) {
            throw new IllegalArgumentException("Este equipo no participa en el partido");
        }

        if (scoringTeam.getId().equals(homeTeam.getId())) {
            this.homeTeamGoals++;
        } else {
            this.awayTeamGoals++;
        }
        this.events.add("Gol: " + playerName + " (" + scoringTeam.getName() + ")");
    }

    public void recordCard(Team team, String playerName, String cardType) {
        if (status != MatchStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("Solo se pueden registrar tarjetas en un partido en curso");
        }
        if (isTeamInMatch(team)) {
            throw new IllegalArgumentException("Este equipo no participa en el partido");
        }
        this.events.add("Tarjeta " + cardType + ": " + playerName + " (" + team.getName() + ")");
    }

    public void finishMatch() {
        if (status != MatchStatus.IN_PROGRESS) {
            throw new IllegalArgumentException("El partido no está en curso");
        }
        this.status = MatchStatus.FINISHED;
        this.events.add("Partido finalizado");

        // Registrar resultado en los equipos
        if (homeTeamGoals > awayTeamGoals) {
            homeTeam.recordWin(homeTeamGoals, awayTeamGoals);
            awayTeam.recordLoss(awayTeamGoals, homeTeamGoals);
        } else if (awayTeamGoals > homeTeamGoals) {
            awayTeam.recordWin(awayTeamGoals, homeTeamGoals);
            homeTeam.recordLoss(homeTeamGoals, awayTeamGoals);
        } else {
            homeTeam.recordDraw(homeTeamGoals, awayTeamGoals);
            awayTeam.recordDraw(awayTeamGoals, homeTeamGoals);
        }
    }

    public void suspendMatch() {
        if (status == MatchStatus.FINISHED) {
            throw new IllegalArgumentException("No se puede suspender un partido finalizado");
        }
        this.status = MatchStatus.SUSPENDED;
        this.events.add("Partido suspendido");
    }

    public boolean isTeamInMatch(Team team) {
        return !homeTeam.getId().equals(team.getId()) && !awayTeam.getId().equals(team.getId());
    }

    public boolean isFinished() {
        return status == MatchStatus.FINISHED;
    }

    public int getTotalGoals() {
        return homeTeamGoals + awayTeamGoals;
    }

    // Getters
    public MatchId getId() {
        return id;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public MatchRound getRound() {
        return round;
    }

    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }

    public String getStadium() {
        return stadium;
    }

    public String getRefereeChief() {
        return refereeChief;
    }

    public int getHomeTeamGoals() {
        return homeTeamGoals;
    }

    public int getAwayTeamGoals() {
        return awayTeamGoals;
    }

    public List<String> getEvents() {
        return new ArrayList<>(events);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Match match = (Match) o;
        return Objects.equals(id, match.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Match{" +
                "id=" + id +
                ", homeTeam=" + homeTeam.getName() +
                ", awayTeam=" + awayTeam.getName() +
                ", status=" + status +
                ", result=" + homeTeamGoals + "-" + awayTeamGoals +
                '}';
    }
}
