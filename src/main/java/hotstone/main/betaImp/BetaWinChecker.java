package hotstone.main.betaImp;

public class BetaWinChecker {
    // This is the win condition for the BetaStone game
    // The winner is the player that devreases the opponent's health to 0 or less
    public boolean isWinConditionMet(int player1Health, int player2Health) {
        return player1Health <= 0 || player2Health <= 0;
    }
}
