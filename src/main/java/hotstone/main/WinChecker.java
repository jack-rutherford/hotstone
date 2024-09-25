package hotstone.main;

import java.util.Optional;

import hotstone.framework.Game;
import hotstone.framework.Player;

public class WinChecker {
    
    /*
     * checks if a player has one, if so returns the winner else returns empty
     */
    public static Optional<Player> checkWin(Game game) {
        if (game.getTurnNumber() == 8) {
            return Optional.of(game.getWinner());
        }

        return Optional.empty();
    }
}
