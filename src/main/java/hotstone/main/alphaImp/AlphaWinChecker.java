package hotstone.main.alphaImp;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;

public class AlphaWinChecker implements WinChecker {

    @Override
    public Player getWinner(Game game) {
        if(game.getTurnNumber() > 13) { 
            return Player.FINDUS;  
        }
        return null; 
    }

}
