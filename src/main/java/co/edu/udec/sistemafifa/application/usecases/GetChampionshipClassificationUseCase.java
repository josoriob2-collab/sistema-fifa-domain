package co.edu.udec.sistemafifa.application.usecases;

import co.edu.udec.sistemafifa.application.dtos.TeamClassificationDTO;
import co.edu.udec.sistemafifa.application.ports.TeamPort;
import co.edu.udec.sistemafifa.domain.model.Team;
import co.edu.udec.sistemafifa.domain.valueobjects.ChampionshipId;

import java.util.List;
import java.util.stream.Collectors;

@SuppressWarnings("unused")
public class GetChampionshipClassificationUseCase {

    private final TeamPort teamPort;

    public GetChampionshipClassificationUseCase(TeamPort teamPort) {
        this.teamPort = teamPort;
    }

    public List<TeamClassificationDTO> execute(ChampionshipId championshipId) {
        return teamPort.getTeamsByChampionship(championshipId)
                .stream()
                .map(this::convertToDTO)
                .sorted((a, b) -> {
                    int pointsCompare = Integer.compare(b.points(), a.points());
                    if (pointsCompare != 0) return pointsCompare;

                    int goalDiffCompare = Integer.compare(b.goalDifference(), a.goalDifference());
                    if (goalDiffCompare != 0) return goalDiffCompare;

                    return Integer.compare(b.goalsFor(), a.goalsFor());
                })
                .collect(Collectors.toList());
    }

    private TeamClassificationDTO convertToDTO(Team team) {
        return new TeamClassificationDTO(
                team.getName(),
                team.getCountry(),
                team.getTotalMatches(),
                team.getWins(),
                team.getDraws(),
                team.getLosses(),
                team.getGoalsFor(),
                team.getGoalsAgainst(),
                team.getGoalDifference(),
                team.getPoints()
        );
    }
}