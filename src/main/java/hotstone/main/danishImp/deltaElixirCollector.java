package hotstone.main.danishImp;

import hotstone.framework.ElixirCollector;

public class deltaElixirCollector implements ElixirCollector{
    final int SEVEN_ELIXIR =7;
    @Override
    public int setManaForTurn(int turn) {
        return SEVEN_ELIXIR;
    }
    
}
