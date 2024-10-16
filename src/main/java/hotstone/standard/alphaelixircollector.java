package hotstone.standard;

import hotstone.framework.ElixirCollector;

public class AlphaElixirCollector implements ElixirCollector {

    @Override
    public int setManaForTurn(int turn) {
        return 3; 
    }

}
