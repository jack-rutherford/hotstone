package hotstone.main.betaImp;

import hotstone.framework.ElixirCollector;

public class BetaElixirCollector implements ElixirCollector {

    @Override
    public int setManaForTurn(int turn) {
        return Math.clamp( (int) Math.ceil((turn-1) / 2), 0, 6) + 1; 
    }

}
