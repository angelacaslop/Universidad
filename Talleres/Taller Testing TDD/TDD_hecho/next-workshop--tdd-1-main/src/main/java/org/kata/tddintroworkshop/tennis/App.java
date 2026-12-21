package org.kata.tddintroworkshop.tennis;

/**
 * Hello world!
 *
 */
public class App 
{
    private int player1Score;
    private int player2Score;

    public App(int player1Score, int player2Score) {
        this.player1Score = player1Score;
        this.player2Score = player2Score;
    }

    public int getPlayer1Score() {
        return player1Score;
    }

    public int getPlayer2Score() {
        return player2Score;
    }

    public App player1Scores() {
        return new App(player1Score + 1, player2Score);
    }

    public App player2Scores() {
        return new App(player1Score, player2Score + 1);
    }

    public String toString() {
        if (player1Score >= 3 && player2Score >= 3) {
            if (player1Score == player2Score) {
                return "deuce";
            } else if (player1Score == player2Score + 1) {
                return "Advantage player 1";
            } else if (player2Score == player1Score + 1) {
                return "Advantage player 2";
            }
            else if (player1Score >= player2Score + 2) {
                return "player 1 wins";
            } else if (player2Score >= player1Score + 2) {
                return "player 2 wins";
            }
        } 
        String[] scoreNames = {"love", "15", "30", "40"};
        return scoreNames[player1Score] + "-" + scoreNames[player2Score];
        
    }

    public static void main( String[] args )
    {
        System.out.println( "Tennis Kata!" );
    }
}
