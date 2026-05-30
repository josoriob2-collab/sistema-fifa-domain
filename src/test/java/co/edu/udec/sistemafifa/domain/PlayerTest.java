package co.edu.udec.sistemafifa.domain;

import co.edu.udec.sistemafifa.domain.enums.PlayerPosition;
import co.edu.udec.sistemafifa.domain.enums.PlayerStatus;
import co.edu.udec.sistemafifa.domain.model.Player;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerId;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerNumber;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PlayerTest {

    @Test
    void debeCrearPlayerValido() {
        var id = PlayerId.generate();
        var number = new PlayerNumber(10);
        var player = new Player(id, "Lionel Messi", number, PlayerPosition.FORWARD);

        assertThat(player.getName()).isEqualTo("Lionel Messi");
        assertThat(player.getNumber().value()).isEqualTo(10);
        assertThat(player.getPosition()).isEqualTo(PlayerPosition.FORWARD);
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.ACTIVE);
        assertThat(player.getGoals()).isZero();
    }

    @Test
    void debeFallarConNombreVacio() {
        var id = PlayerId.generate();
        var number = new PlayerNumber(7);
        assertThatThrownBy(() -> new Player(id, "", number, PlayerPosition.MIDFIELDER))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("nombre del jugador es obligatorio");
    }

    @Test
    void debeAnotarGolCorrectamente() {
        var id = PlayerId.generate();
        var number = new PlayerNumber(9);
        var player = new Player(id, "Cristiano Ronaldo", number, PlayerPosition.FORWARD);

        player.scoreGoal();
        assertThat(player.getGoals()).isEqualTo(1);

        player.scoreGoal();
        assertThat(player.getGoals()).isEqualTo(2);
    }

    @Test
    void debeRecuperarseDeUnaLesion() {
        var id = PlayerId.generate();
        var number = new PlayerNumber(4);
        var player = new Player(id, "Sergio Ramos", number, PlayerPosition.DEFENDER);

        player.injure();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.INJURED);
        assertThat(player.canPlay()).isFalse();

        player.recover();
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.ACTIVE);
        assertThat(player.canPlay()).isTrue();
    }

    @Test
    void debeSuspendersePorDosAmarillos() {
        var id = PlayerId.generate();
        var number = new PlayerNumber(5);
        var player = new Player(id, "Gerard Piqué", number, PlayerPosition.DEFENDER);

        player.receiveYellowCard();
        assertThat(player.getYellowCards()).isEqualTo(1);
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.ACTIVE);

        player.receiveYellowCard();
        assertThat(player.getYellowCards()).isEqualTo(2);
        assertThat(player.getStatus()).isEqualTo(PlayerStatus.SUSPENDED);
        assertThat(player.canPlay()).isFalse();
    }
}