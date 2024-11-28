package hotstone.main.deltaImp;

import hotstone.framework.ElixirCollector;
import hotstone.framework.Player;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.standard.StandardDeck;

public class DeltaGameBuilder extends AlphaGameBuilder {

    @Override
    public ElixirCollector getGameManaCollector() {
        return new DeltaElixirCollector();
    }

    @Override
    public StandardDeck getStartDeck(Player player) {
        return new DishDeck(player);
    }

}