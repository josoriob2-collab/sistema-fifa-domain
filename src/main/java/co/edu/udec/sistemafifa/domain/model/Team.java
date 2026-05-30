package co.edu.udec.sistemafifa.domain.model;

import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("unused")
public class Team {
    private final TeamId id;
    private final String name;
    private final String country;
    private final String technicalDirector;
    private final List<Player> players;
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;

    public Team(TeamId id, String name, String country, String technicalDirector) {
        if (id == null) {
            throw new IllegalArgumentException("TeamId no puede ser nulo");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo es obligatorio");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("El país es obligatorio");
        }
        if (technicalDirector == null || technicalDirector.isBlank()) {
            throw new IllegalArgumentException("El director técnico es obligatorio");
        }

        this.id = id;
        this.name = name;
        this.country = country;
        this.technicalDirector = technicalDirector;
        this.players = new ArrayList<>();
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
    }

    public void addPlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("El jugador no puede ser nulo");
        }
        if (players.size() >= 23) {
            throw new IllegalArgumentException("Un equipo no puede tener más de 23 jugadores");
        }
        players.add(player);
    }

    public void recordWin(int goalsScored, int goalsConceded) {
        if (goalsScored < 0 || goalsConceded < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        this.wins++;
        this.goalsFor += goalsScored;
        this.goalsAgainst += goalsConceded;
    }

    public void recordDraw(int goalsScored, int goalsConceded) {
        if (goalsScored < 0 || goalsConceded < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        this.draws++;
        this.goalsFor += goalsScored;
        this.goalsAgainst += goalsConceded;
    }

    public void recordLoss(int goalsScored, int goalsConceded) {
        if (goalsScored < 0 || goalsConceded < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        this.losses++;
        this.goalsFor += goalsScored;
        this.goalsAgainst += goalsConceded;
    }

    public int getPoints() {
        return (wins * 3) + draws;
    }

    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    public int getTotalMatches() {
        return wins + draws + losses;
    }

    // Getters
    public TeamId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getTechnicalDirector() {
        return technicalDirector;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public int getWins() {
        return wins;
    }

    public int getDraws() {
        return draws;
    }

    public int getLosses() {
        return losses;
    }

    public int getGoalsFor() {
        return goalsFor;
    }

    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return Objects.equals(id, team.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Team{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", points=" + getPoints() +
                '}';
    }
}
