package hotstone.main.betaImp;

import hotstone.framework.ElixirCollector;

public class BetaElixirCollector implements ElixirCollector {

    @Override
    public int setManaForTurn(int turn) {
        return clamp((int) Math.ceil((turn-1) / 2), 0, 6) + 1; 
    }
    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

}
