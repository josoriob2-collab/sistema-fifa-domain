package co.edu.udec.sistemafifa.domain.model;

import co.edu.udec.sistemafifa.domain.enums.PlayerPosition;
import co.edu.udec.sistemafifa.domain.enums.PlayerStatus;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerId;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerNumber;

import java.util.Objects;

@SuppressWarnings("unused")
public class Player {
    private final PlayerId id;
    private final String name;
    private final PlayerNumber number;
    private final PlayerPosition position;
    private PlayerStatus status;
    private int yellowCards;
    private int goals;
    private int assists;

    public Player(PlayerId id, String name, PlayerNumber number, PlayerPosition position) {
        if (id == null) {
            throw new IllegalArgumentException("PlayerId no puede ser nulo");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del jugador es obligatorio");
        }
        if (number == null) {
            throw new IllegalArgumentException("El número de camiseta es obligatorio");
        }
        if (position == null) {
            throw new IllegalArgumentException("La posición es obligatoria");
        }

        this.id = id;
        this.name = name;
        this.number = number;
        this.position = position;
        this.status = PlayerStatus.ACTIVE;
        this.yellowCards = 0;
        this.goals = 0;
        this.assists = 0;
    }

    public void scoreGoal() {
        if (status == PlayerStatus.SUSPENDED) {
            throw new IllegalArgumentException("Un jugador suspendido no puede anotar goles");
        }
        this.goals++;
    }

    public void addAssist() {
        if (status == PlayerStatus.SUSPENDED) {
            throw new IllegalArgumentException("Un jugador suspendido no puede dar asistencias");
        }
        this.assists++;
    }

    public void receiveYellowCard() {
        if (status == PlayerStatus.SUSPENDED) {
            throw new IllegalArgumentException("Un jugador ya suspendido no puede recibir tarjetas");
        }
        this.yellowCards++;
        if (yellowCards >= 2) {
            suspend();
        }
    }

    public void suspend() {
        this.status = PlayerStatus.SUSPENDED;
    }

    public void injure() {
        this.status = PlayerStatus.INJURED;
    }

    public void recover() {
        this.status = PlayerStatus.ACTIVE;
    }

    public boolean canPlay() {
        return status == PlayerStatus.ACTIVE;
    }

    // Getters
    public PlayerId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PlayerNumber getNumber() {
        return number;
    }

    public PlayerPosition getPosition() {
        return position;
    }

    public PlayerStatus getStatus() {
        return status;
    }

    public int getYellowCards() {
        return yellowCards;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(id, player.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Player{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", number=" + number +
                ", position=" + position +
                ", status=" + status +
                ", goals=" + goals +
                '}';
    }
}