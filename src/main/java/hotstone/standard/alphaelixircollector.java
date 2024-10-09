package hotstone.standard;

import hotstone.framework.elixircollector;

public class AlphaElixirCollector implements elixircollector {

    @Override
    public int setManaForTurn(int turn) {
        return 3; 
    }

}
