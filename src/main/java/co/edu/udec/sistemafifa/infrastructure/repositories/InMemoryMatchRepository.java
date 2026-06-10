package co.edu.udec.sistemafifa.infrastructure.repositories;

import co.edu.udec.sistemafifa.application.ports.MatchPort;
import co.edu.udec.sistemafifa.domain.model.Match;
import co.edu.udec.sistemafifa.domain.valueobjects.MatchId;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;
import co.edu.udec.sistemafifa.domain.enums.MatchRound;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class InMemoryMatchRepository implements MatchPort {

    private final Map<MatchId, Match> matches = new HashMap<>();
    private final Map<ChampionshipId, List<MatchId>> championshipMatches = new HashMap<>();

    @Override
    public Optional<Match> getMatchById(MatchId id) {
        return Optional.ofNullable(matches.get(id));
    }

    @Override
    public List<Match> getMatchesByChampionship(ChampionshipId championshipId) {
        return championshipMatches.getOrDefault(championshipId, new ArrayList<>())
                .stream()
                .map(matches::get)
                .collect(Collectors.toList());
    }

    @Override
    public List<Match> getMatchesByRound(ChampionshipId championshipId, MatchRound round) {
        return getMatchesByChampionship(championshipId)
                .stream()
                .filter(m -> m.getRound() == round)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isStadiumAvailable(String stadiumName, LocalDateTime dateTime) {
        return matches.values()
                .stream()
                .noneMatch(m -> m.getStadium().equals(stadiumName) &&
                        m.getScheduledDate().equals(dateTime));
    }

    @Override
    public void saveMatch(Match match) {
        matches.put(match.getId(), match);
    }

    public void addMatchToChampionship(ChampionshipId championshipId, Match match) {
        saveMatch(match);
        championshipMatches.computeIfAbsent(championshipId, k -> new ArrayList<>())
                .add(match.getId());
    }
}