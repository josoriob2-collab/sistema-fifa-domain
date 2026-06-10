package co.edu.udec.sistemafifa.interfaces.cli;

import co.edu.udec.sistemafifa.application.dtos.MatchDTO;
import co.edu.udec.sistemafifa.application.dtos.PlayerStatsDTO;
import co.edu.udec.sistemafifa.application.dtos.SuspendedPlayerDTO;
import co.edu.udec.sistemafifa.application.dtos.TeamClassificationDTO;
import co.edu.udec.sistemafifa.application.ports.*;
import co.edu.udec.sistemafifa.application.usecases.*;
import co.edu.udec.sistemafifa.domain.enums.*;
import co.edu.udec.sistemafifa.domain.model.*;
import co.edu.udec.sistemafifa.domain.valueobjects.*;
import co.edu.udec.sistemafifa.infrastructure.repositories.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SuppressWarnings("unused")
public class FIFAApplicationCLI {

    private final ChampionshipPort championshipRepository;
    private final TeamPort teamRepository;
    private final PlayerPort playerRepository;
    private final MatchPort matchRepository;

    private final GetChampionshipClassificationUseCase classificationUseCase;
    private final GetSuspendedPlayersUseCase suspendedPlayersUseCase;
    private final GetPlayerStatsUseCase playerStatsUseCase;
    private final GetMatchesByRoundUseCase matchesByRoundUseCase;
    private final VerifyStadiumAvailabilityUseCase stadiumAvailabilityUseCase;

    private ChampionshipId currentChampionshipId;
    private TeamId team1Id;
    private PlayerId player1Id;

    public FIFAApplicationCLI() {
        // Inicializar repositories
        this.championshipRepository = new InMemoryChampionshipRepository();
        this.teamRepository = new InMemoryTeamRepository();
        this.playerRepository = new InMemoryPlayerRepository();
        this.matchRepository = new InMemoryMatchRepository();

        // Inicializar casos de uso
        this.classificationUseCase = new GetChampionshipClassificationUseCase(teamRepository);
        this.suspendedPlayersUseCase = new GetSuspendedPlayersUseCase(playerRepository);
        this.playerStatsUseCase = new GetPlayerStatsUseCase(playerRepository);
        this.matchesByRoundUseCase = new GetMatchesByRoundUseCase(matchRepository);
        this.stadiumAvailabilityUseCase = new VerifyStadiumAvailabilityUseCase(matchRepository);
    }

    public static void main(String[] args) {
        FIFAApplicationCLI app = new FIFAApplicationCLI();
        app.initializeSampleData();
        app.runDemonstration();
    }

    private void initializeSampleData() {
        System.out.println("=== INICIALIZANDO DATOS DE PRUEBA ===\n");

        // Crear campeonato
        currentChampionshipId = ChampionshipId.generate();
        Championship championship = new Championship(
                currentChampionshipId,
                "Copa Mundial 2026",
                "Internacional",
                LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 7, 15),
                32
        );
        championshipRepository.saveChampionship(championship);
        System.out.println("✓ Campeonato creado: " + championship.getName());

        // Crear equipos
        team1Id = TeamId.generate();
        Team team1 = new Team(team1Id, "Argentina", "Argentina", "Lionel Scaloni");
        team1.recordWin(3, 0);
        team1.recordWin(2, 1);
        ((InMemoryTeamRepository) teamRepository).addTeamToChampionship(currentChampionshipId, team1);
        System.out.println("✓ Equipo 1 creado: Argentina");

        TeamId team2Id = TeamId.generate();
        Team team2 = new Team(team2Id, "Brasil", "Brasil", "Carlo Ancelotti");
        team2.recordWin(2, 0);
        team2.recordDraw(1, 1);
        ((InMemoryTeamRepository) teamRepository).addTeamToChampionship(currentChampionshipId, team2);
        System.out.println("✓ Equipo 2 creado: Brasil\n");

        // Crear jugadores
        player1Id = PlayerId.generate();
        Player player1 = new Player(player1Id, "Lionel Messi", new PlayerNumber(10), PlayerPosition.FORWARD);
        player1.scoreGoal();
        player1.scoreGoal();
        player1.scoreGoal();
        ((InMemoryPlayerRepository) playerRepository).addPlayerToTeam(team1Id, player1);
        System.out.println("✓ Jugador 1 creado: Lionel Messi (3 goles)");

        PlayerId player2Id = PlayerId.generate();
        Player player2 = new Player(player2Id, "Sergio Ramos", new PlayerNumber(4), PlayerPosition.DEFENDER);
        player2.receiveYellowCard();
        player2.receiveYellowCard();
        ((InMemoryPlayerRepository) playerRepository).addPlayerToTeam(team1Id, player2);
        System.out.println("✓ Jugador 2 creado: Sergio Ramos (suspendido)\n");

        // Crear partidos
        MatchId match1Id = MatchId.generate();
        Match match1 = new Match(
                match1Id,
                team1,
                team2,
                MatchRound.INITIAL,
                LocalDateTime.of(2026, 6, 5, 20, 0),
                "Estadio Monumental",
                "Pierluigi Collina"
        );
        match1.startMatch();
        match1.recordGoal(team1, "Lionel Messi");
        match1.recordGoal(team1, "Lionel Messi");
        match1.recordGoal(team2, "Vinícius Jr");
        match1.finishMatch();
        ((InMemoryMatchRepository) matchRepository).addMatchToChampionship(currentChampionshipId, match1);
        System.out.println("✓ Partido 1 creado: Argentina 2-1 Brasil\n");
    }

    private void runDemonstration() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN DE LOS 5 CASOS DE USO");
        System.out.println("=".repeat(70) + "\n");

        demonstrateCase1_Classification();
        demonstrateCase2_SuspendedPlayers();
        demonstrateCase3_PlayerStats();
        demonstrateCase4_MatchesByRound();
        demonstrateCase5_StadiumAvailability();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("FIN DE LA DEMOSTRACIÓN");
        System.out.println("=".repeat(70) + "\n");
    }

    private void demonstrateCase1_Classification() {
        System.out.println("\n[CASO DE USO 1] Obtener Tabla de Posiciones");
        System.out.println("-".repeat(70));

        List<TeamClassificationDTO> classification = classificationUseCase.execute(currentChampionshipId);

        System.out.printf("%-20s | %5s | %5s | %5s | %5s | %5s | %5s | %5s%n",
                "EQUIPO", "PJ", "G", "E", "P", "GF", "GC", "PTS");
        System.out.println("-".repeat(70));

        for (TeamClassificationDTO team : classification) {
            System.out.printf("%-20s | %5d | %5d | %5d | %5d | %5d | %5d | %5d%n",
                    team.teamName(),
                    team.matches(),
                    team.wins(),
                    team.draws(),
                    team.losses(),
                    team.goalsFor(),
                    team.goalsAgainst(),
                    team.points()
            );
        }
    }

    private void demonstrateCase2_SuspendedPlayers() {
        System.out.println("\n[CASO DE USO 2] Listar Jugadores Suspendidos");
        System.out.println("-".repeat(70));

        List<SuspendedPlayerDTO> suspendedPlayers = suspendedPlayersUseCase.execute(team1Id);

        if (suspendedPlayers.isEmpty()) {
            System.out.println("No hay jugadores suspendidos en este equipo.");
        } else {
            System.out.printf("%-20s | %5s | %10s | %8s | %20s%n",
                    "NOMBRE", "NUM", "POSICIÓN", "TARJETAS", "MOTIVO");
            System.out.println("-".repeat(70));

            for (SuspendedPlayerDTO player : suspendedPlayers) {
                System.out.printf("%-20s | %5d | %10s | %8d | %20s%n",
                        player.playerName(),
                        player.number(),
                        player.position(),
                        player.yellowCards(),
                        player.reason()
                );
            }
        }
    }

    private void demonstrateCase3_PlayerStats() {
        System.out.println("\n[CASO DE USO 3] Obtener Estadísticas de Jugador");
        System.out.println("-".repeat(70));

        PlayerStatsDTO stats = playerStatsUseCase.execute(player1Id);

        System.out.println("Jugador: " + stats.playerName());
        System.out.println("Número: " + stats.number());
        System.out.println("Posición: " + stats.position());
        System.out.println("Estado: " + stats.status());
        System.out.println("Goles: " + stats.goals());
        System.out.println("Asistencias: " + stats.assists());
        System.out.println("Tarjetas Amarillas: " + stats.yellowCards());
    }

    private void demonstrateCase4_MatchesByRound() {
        System.out.println("\n[CASO DE USO 4] Consultar Partidos de una Ronda");
        System.out.println("-".repeat(70));

        List<MatchDTO> matches = matchesByRoundUseCase.execute(currentChampionshipId, MatchRound.INITIAL);

        if (matches.isEmpty()) {
            System.out.println("No hay partidos en esta ronda.");
        } else {
            System.out.printf("%-30s | %-15s | %10s | %10s%n",
                    "PARTIDO", "ESTADIO", "RESULTADO", "ESTADO");
            System.out.println("-".repeat(70));

            for (MatchDTO match : matches) {
                String resultado = match.homeTeamGoals() + "-" + match.awayTeamGoals();
                String partido = match.homeTeam() + " vs " + match.awayTeam();
                System.out.printf("%-30s | %-15s | %10s | %10s%n",
                        partido,
                        match.stadium(),
                        resultado,
                        match.status()
                );
            }
        }
    }

    private void demonstrateCase5_StadiumAvailability() {
        System.out.println("\n[CASO DE USO 5] Verificar Disponibilidad de Estadio");
        System.out.println("-".repeat(70));

        LocalDateTime testDate = LocalDateTime.of(2026, 6, 10, 20, 0);
        VerifyStadiumAvailabilityUseCase.StadiumAvailabilityResult result1 =
                stadiumAvailabilityUseCase.execute("Estadio Monumental", testDate);

        System.out.println("Estadio: " + result1.stadiumName());
        System.out.println("Fecha/Hora: " + result1.scheduledDate());
        System.out.println("Disponible: " + (result1.available() ? "✓ SÍ" : "✗ NO"));
        System.out.println("Mensaje: " + result1.message());

        System.out.println();

        LocalDateTime testDate2 = LocalDateTime.of(2026, 6, 5, 20, 0);
        VerifyStadiumAvailabilityUseCase.StadiumAvailabilityResult result2 =
                stadiumAvailabilityUseCase.execute("Estadio Monumental", testDate2);

        System.out.println("Estadio: " + result2.stadiumName());
        System.out.println("Fecha/Hora: " + result2.scheduledDate());
        System.out.println("Disponible: " + (result2.available() ? "✓ SÍ" : "✗ NO"));
        System.out.println("Mensaje: " + result2.message());
    }
}