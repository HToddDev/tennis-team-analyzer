package com.tennisteam.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.time.LocalDate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {

    @ParameterizedTest
    @MethodSource("provideDataForMatch")
    void testMatchConstruction(LocalDate date, String teamA, String teamB,
                               String playerA, String playerB, String scoreA, String scoreB) {
        // Act
        Match match = new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB);

        // Assert
        assertEquals(date, match.getDate());
        assertEquals(teamA, match.getTeamA());
        assertEquals(teamB, match.getTeamB());
        assertEquals(playerA, match.getPlayerA());
        assertEquals(playerB, match.getPlayerB());
        assertEquals(scoreA, match.getScoreA());
        assertEquals(scoreB, match.getScoreB());
    }

    private static Stream<Arguments> provideDataForMatch() {
        return Stream.of(
                Arguments.of(
                        LocalDate.of(2024, 1, 1),
                        "Team A", "Team B",
                        "Player A1", "Player B1",
                        "6-4", "3-6"
                ),
                Arguments.of(
                        LocalDate.of(2023, 6, 15),
                        "Federer FC", "Nadal United",
                        "Roger Federer", "Rafael Nadal",
                        "7-6, 6-4", "6-7, 4-6"
                )
        );
    }

    @Test
    public void testMatchDateNotNull() {

        LocalDate date = LocalDate.of(2024, 5, 20);
        Match match = new Match(date, "Team X", "Team Y", "Player X", "Player Y", "6-3", "4-6");


        assertNotNull(match.getDate(), "Match date should not be null");
    }
    @Test
    public void testMatchDateNull() {
        LocalDate date = LocalDate.of(2024, 5, 20);
    }

    @Test
    public void testMatchTypes() {
        LocalDate date = LocalDate.of(2024, 5, 20);
        Match match = new Match(date, "Team X", "Team Y", "Player X", "Player Y", "6-3", "4-6");

        assertTrue(match.getTeamA() instanceof String, "Team A should be of type String");
        assertTrue(match.getTeamB() instanceof String, "Team B should be of type String");
        assertTrue(match.getPlayerA() instanceof String, "Player A should be of type String");
        assertTrue(match.getPlayerB() instanceof String, "Player B should be of type String");
        assertTrue(match.getScoreA() instanceof String, "Score A should be of type String");
        assertTrue(match.getScoreB() instanceof String, "Score B should be of type String");
    }

}