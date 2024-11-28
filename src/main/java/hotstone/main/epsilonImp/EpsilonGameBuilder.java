package hotstone.main.epsilonImp;

import hotstone.framework.Player;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.main.herotypes.FrenchChef;
import hotstone.main.herotypes.ItalianChef;
import hotstone.standard.GameConstants;
import hotstone.standard.HeroImpl;

public class EpsilonGameBuilder extends AlphaGameBuilder {

    @Override
    public HeroImpl getPlayer1Hero() {
        return new FrenchChef(3, 10, false, GameConstants.FRENCH_CHEF_HERO_TYPE, Player.FINDUS);
    }

    @Override
    public HeroImpl getPlayer2Hero() {
        return new ItalianChef(3, 10, false, GameConstants.ITALIAN_CHEF_HERO_TYPE, Player.PEDDERSEN);
    }
    
}