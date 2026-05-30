package co.edu.udec.sistemafifa.domain;

import co.edu.udec.sistemafifa.domain.model.Championship;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.*;

class ChampionshipTest {

    @Test
    void debeCrearChampionshipValido() {
        var id = ChampionshipId.generate();
        var championship = new Championship(
                id,
                "Copa Mundial 2026",
                "Internacional",
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 7, 15),
                32
        );

        assertThat(championship.getName()).isEqualTo("Copa Mundial 2026");
        assertThat(championship.getLeague()).isEqualTo("Internacional");
        assertThat(championship.getTotalTeams()).isEqualTo(32);
        assertThat(championship.isActive()).isTrue();
    }

    @Test
    void debeFallarConNombreVacio() {
        var id = ChampionshipId.generate();
        assertThatThrownBy(() -> new Championship(
                id,
                "",
                "Internacional",
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 7, 15),
                32
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("nombre del campeonato es obligatorio");
    }

    @Test
    void debeFallarSiFechaFinEsAnteriorAFechaInicio() {
        var id = ChampionshipId.generate();
        assertThatThrownBy(() -> new Championship(
                id,
                "Copa Mundial 2026",
                "Internacional",
                LocalDate.of(2026, 7, 15),
                LocalDate.of(2026, 6, 1),
                32
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("fecha de fin no puede ser anterior");
    }

    @Test
    void debeFinalizarChampionshipCorrectamente() {
        var id = ChampionshipId.generate();
        var championship = new Championship(
                id,
                "Copa Mundial 2026",
                "Internacional",
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 7, 15),
                32
        );

        championship.finishChampionship();
        assertThat(championship.isActive()).isFalse();
    }
}
