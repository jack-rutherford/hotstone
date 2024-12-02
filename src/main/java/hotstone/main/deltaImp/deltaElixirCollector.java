package hotstone.main.deltaImp;

import hotstone.framework.ElixirCollector;

public class DeltaElixirCollector implements ElixirCollector{
    final int SEVEN_ELIXIR =7;
    @Override
    public int setManaForTurn(int turn) {
        return SEVEN_ELIXIR;
    }
    
}

