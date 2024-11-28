package hotstone.main.gammaImp;

import hotstone.framework.Player;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.main.herotypes.DanishChef;
import hotstone.main.herotypes.ThaiChef;
import hotstone.standard.GameConstants;
import hotstone.standard.HeroImpl;
public class GammaGameBuilder extends AlphaGameBuilder {

    @Override
    public HeroImpl getPlayer1Hero() {
        return new ThaiChef(3, 10, false, GameConstants.THAI_CHEF_HERO_TYPE, Player.FINDUS);
    }

    @Override
    public HeroImpl getPlayer2Hero() {
        return new DanishChef(3, 10, false, GameConstants.DANISH_CHEF_HERO_TYPE, Player.PEDDERSEN);
    }

}
