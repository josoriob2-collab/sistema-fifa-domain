package co.edu.udec.sistemafifa.domain.model;

import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.time.LocalDate;

@SuppressWarnings("unused")
public class Championship {
    private final ChampionshipId id;
    private final String name;
    private final String league;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final int totalTeams;
    private boolean active;

    public Championship(ChampionshipId id, String name, String league,
                        LocalDate startDate, LocalDate endDate, int totalTeams) {
        if (id == null) {
            throw new IllegalArgumentException("ChampionshipId no puede ser nulo");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del campeonato es obligatorio");
        }
        if (league == null || league.isBlank()) {
            throw new IllegalArgumentException("La liga es obligatoria");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Las fechas son obligatorias");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la de inicio");
        }
        if (totalTeams <= 0) {
            throw new IllegalArgumentException("El total de equipos debe ser mayor a 0");
        }

        this.id = id;
        this.name = name;
        this.league = league;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalTeams = totalTeams;
        this.active = true;
    }

    public void startChampionship() {
        if (!active) {
            throw new IllegalArgumentException("El campeonato ya finalizó");
        }
    }

    public void finishChampionship() {
        if (!active) {
            throw new IllegalArgumentException("El campeonato ya está finalizado");
        }
        this.active = false;
    }

    // Getters
    public ChampionshipId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLeague() {
        return league;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getTotalTeams() {
        return totalTeams;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return "Championship{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", league='" + league + '\'' +
                ", active=" + active +
                '}';
    }
}