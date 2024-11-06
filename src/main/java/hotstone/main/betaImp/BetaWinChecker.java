package hotstone.main.betaImp;

import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;

public class BetaWinChecker implements WinChecker {

    @Override
    public Player getWinner(Game game) {
        // This is the win condition for the BetaStone game
        // The winner is the player that devreases the opponent's health to 0 or less

        // Get the players
        Player player1 = game.getPlayerInTurn();
        Hero hero1 = game.getHero(player1);

        Player player2 = player1 == Player.FINDUS ? Player.PEDDERSEN : Player.FINDUS;
        Hero hero2 = game.getHero(player2);

        // Check if the health of the players is less than or equal to 0
        if (hero1.getHealth() <= 0) {
            return player2;
        } else if (hero2.getHealth() <= 0) {
            return player1;
        }

        return null;
    }
}
