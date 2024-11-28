package hotstone.main.betaImp;

import hotstone.framework.ElixirCollector;
import hotstone.framework.WinChecker;
import hotstone.main.alphaImp.AlphaGameBuilder;

public class BetaGameBuilder extends AlphaGameBuilder {

    @Override
    public ElixirCollector getGameManaCollector() {
        return new BetaElixirCollector();
    }

    @Override
    public WinChecker getWinChecker() {
        return new BetaWinChecker();
    }

}
