package co.edu.udec.sistemafifa.infrastructure.repositories;

import co.edu.udec.sistemafifa.application.ports.TeamPort;
import co.edu.udec.sistemafifa.domain.model.Team;
import co.edu.udec.sistemafifa.domain.valueobjects.TeamId;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.*;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class InMemoryTeamRepository implements TeamPort {

    private final Map<TeamId, Team> teams = new HashMap<>();
    private final Map<ChampionshipId, List<TeamId>> championshipTeams = new HashMap<>();

    @Override
    public Optional<Team> getTeamById(TeamId id) {
        return Optional.ofNullable(teams.get(id));
    }

    @Override
    public List<Team> getTeamsByChampionship(ChampionshipId championshipId) {
        return championshipTeams.getOrDefault(championshipId, new ArrayList<>())
                .stream()
                .map(teams::get)
                .collect(Collectors.toList());
    }

    @Override
    public void saveTeam(Team team) {
        teams.put(team.getId(), team);
    }

    public void addTeamToChampionship(ChampionshipId championshipId, Team team) {
        saveTeam(team);
        championshipTeams.computeIfAbsent(championshipId, k -> new ArrayList<>())
                .add(team.getId());
    }
}