package co.edu.udec.sistemafifa.application.ports;

import co.edu.udec.sistemafifa.domain.model.Championship;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.Optional;

@SuppressWarnings("unused")
public interface ChampionshipPort {

    /**
     * Obtiene un campeonato por su ID
     */
    Optional<Championship> getChampionshipById(ChampionshipId id);

    /**
     * Obtiene todos los campeonatos
     */
    java.util.List<Championship> getAllChampionships();

    /**
     * Guarda un campeonato
     */
    void saveChampionship(Championship championship);
}