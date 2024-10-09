package hotstone.standard;

import hotstone.framework.elixircollector;

public class BetaElixirCollector implements elixircollector {

    @Override
    public int setManaForTurn(int turn) {
        return Math.clamp( (int) Math.ceil(turn % 2), 1, 7); 
    }

}
