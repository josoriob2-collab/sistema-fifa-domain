package co.edu.udec.sistemafifa.domain;

import co.edu.udec.sistemafifa.domain.valueobjects.PlayerNumber;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PlayerNumberTest {

    @Test
    void debeCrearPlayerNumberValido() {
        var playerNumber = new PlayerNumber(7);
        assertThat(playerNumber.value()).isEqualTo(7);
    }

    @Test
    void debeFallarConNumeroBajoDe1() {
        assertThatThrownBy(() -> new PlayerNumber(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("debe estar entre 1 y 99");
    }

    @Test
    void debeFallarConNumeroMayorA99() {
        assertThatThrownBy(() -> new PlayerNumber(100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("debe estar entre 1 y 99");
    }

    @Test
    void debeConvertirAStringCorrectamente() {
        var playerNumber = new PlayerNumber(10);
        assertThat(playerNumber.toString()).isEqualTo("10");
    }
}
