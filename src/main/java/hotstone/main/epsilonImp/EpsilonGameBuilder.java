package hotstone.main.epsilonImp;

import hotstone.framework.Player;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.main.herotypes.FrenchChef;
import hotstone.main.herotypes.ItalianChef;
import hotstone.standard.HeroImpl;

public class EpsilonGameBuilder extends AlphaGameBuilder {

    @Override
    public HeroImpl getPlayer1Hero() {
        return new FrenchChef(3, 10, false, "type", Player.FINDUS);
    }

    @Override
    public HeroImpl getPlayer2Hero() {
        return new ItalianChef(3, 10, false, "type", Player.PEDDERSEN);
    }
    
}