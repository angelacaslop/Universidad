package org.kata.tddintroworkshop.tennis;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;



public class TennisTest {

    @Test //0-0
    void whenStarting_shouldReturnLoveLove() {
        var game = new App(0, 0);

        var score = game.toString();

        assertEquals("love-love", score);
    }


    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 0",
            "2, 0",
            "3, 0",
            "0, 1",
            "0, 2",
            "0, 3",
            "1, 1",
            "2, 2",
            "1, 2",
            "2, 1",
            "3, 1",
            "1, 3",
            "2, 3",
            "3, 2",
    })
    void whenPlayer1ScoresOutsideDeuce_thenScoreIsOnePointHigher(int player1Score, int player2Score) {
        var game = new App(player1Score, player2Score);

        var gameSecond = game.player1Scores();

        assertEquals(1, gameSecond.getPlayer1Score() - game.getPlayer1Score());
        assertEquals(0, gameSecond.getPlayer2Score() - game.getPlayer2Score());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 0",
            "2, 0",
            "3, 0",
            "0, 1",
            "0, 2",
            "0, 3",
            "1, 1",
            "2, 2",
            "1, 2",
            "2, 1",
            "3, 1",
            "1, 3",
            "2, 3",
            "3, 2",
    })
    void whenPlayer2ScoresOutsideDeuce_thenScoreIsOnePointHigher(int player1Score, int player2Score) {
        var game = new App(player1Score, player2Score);

        var gameSecond = game.player2Scores();

        assertEquals(1, gameSecond.getPlayer2Score() - game.getPlayer2Score());
        assertEquals(0, gameSecond.getPlayer1Score() - game.getPlayer1Score());
    }

    @Test 
    void whenScoreIs33_thenScoreIsDeuce() {
        var game = new App(3, 3);

        var score = game.toString();

        assertEquals("deuce", score);
    }

    @Test 
    void whenPlayer1ScoresAtDeuce_thenScoreIsAdvantagePlayer1() {
        var game = new App(3, 3);

        var gameSecond = game.player1Scores();
        var score = gameSecond.toString();

        assertEquals("Advantage player 1", score);
    }

    @Test
    void whenPlayer2ScoresAtDeuce_thenScoreIsAdvantagePlayer2() {
        var game = new App(3, 3);

        var gameSecond = game.player2Scores();
        var score = gameSecond.toString();

        assertEquals("Advantage player 2", score);
    }
    
    @Test 
    void whenPlayer1ScoresAtAdvantage_thenPlayer1Wins() {
        var game = new App(4, 3);

        var gameSecond = game.player1Scores();
        var score = gameSecond.toString();

        assertEquals("player 1 wins", score);
    }

    @Test 
    void whenPlayer2ScoresAtAdvantage_thenPlayer2Wins() {
        var game = new App(3, 4);

        var gameSecond = game.player2Scores();
        var score = gameSecond.toString();

        assertEquals("player 2 wins", score);
    }
}