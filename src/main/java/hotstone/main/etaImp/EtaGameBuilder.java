package hotstone.main.etaImp;

import hotstone.framework.Player;
import hotstone.main.deltaImp.DeltaGameBuilder;
import hotstone.standard.StandardDeck;

public class EtaGameBuilder extends DeltaGameBuilder {

    @Override
    public StandardDeck getStartDeck(Player player) {
        return new EtaDeck(player);
    }

}
