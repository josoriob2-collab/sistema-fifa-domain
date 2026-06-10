package co.edu.udec.sistemafifa.infrastructure.repositories;

import co.edu.udec.sistemafifa.application.ports.PlayerPort;
import co.edu.udec.sistemafifa.domain.model.Player;
import co.edu.udec.sistemafifa.domain.valueobjects.PlayerId;
import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;
import co.edu.udec.sistemafifa.domain.enums.PlayerStatus;

import java.util.*;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class InMemoryPlayerRepository implements PlayerPort {

    private final Map<PlayerId, Player> players = new HashMap<>();
    private final Map<TeamId, List<PlayerId>> teamPlayers = new HashMap<>();

    @Override
    public Optional<Player> getPlayerById(PlayerId id) {
        return Optional.ofNullable(players.get(id));
    }

    @Override
    public List<Player> getPlayersByTeam(TeamId teamId) {
        return teamPlayers.getOrDefault(teamId, new ArrayList<>())
                .stream()
                .map(players::get)
                .collect(Collectors.toList());
    }

    @Override
    public List<Player> getPlayersByStatus(TeamId teamId, PlayerStatus status) {
        return getPlayersByTeam(teamId)
                .stream()
                .filter(p -> p.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public void savePlayer(Player player) {
        players.put(player.getId(), player);
    }

    public void addPlayerToTeam(TeamId teamId, Player player) {
        savePlayer(player);
        teamPlayers.computeIfAbsent(teamId, k -> new ArrayList<>())
                .add(player.getId());
    }
}