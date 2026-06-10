package co.edu.udec.sistemafifa.infrastructure.repositories;

import co.edu.udec.sistemafifa.application.ports.ChampionshipPort;
import co.edu.udec.sistemafifa.domain.model.Championship;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.*;

@SuppressWarnings("unused")
public class InMemoryChampionshipRepository implements ChampionshipPort {

    private final Map<ChampionshipId, Championship> championships = new HashMap<>();

    @Override
    public Optional<Championship> getChampionshipById(ChampionshipId id) {
        return Optional.ofNullable(championships.get(id));
    }

    @Override
    public List<Championship> getAllChampionships() {
        return new ArrayList<>(championships.values());
    }

    @Override
    public void saveChampionship(Championship championship) {
        championships.put(championship.getId(), championship);
    }

    // Método para datos de prueba
    public void initializeSampleData() {
        // Aquí irían datos de ejemplo
    }
}