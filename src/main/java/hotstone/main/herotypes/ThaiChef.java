package hotstone.main.herotypes;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class ThaiChef extends HeroImpl{

    public ThaiChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
    }

    @Override
    public Power createPower() {
        return new Power("Chili", 
                  "Opp H: (0,-2) to say “opponent hero suffer (0,-2) on (mana, health)”",
                  2);
    }

    @Override
    public Status usePower(Game game, Player who) {
        // Power Chili: Opp H: (0,-2) to say “opponent hero suffer (0,-2) on (mana, health)”
        super.usePower(game, who);
        HeroImpl opponent = (HeroImpl) game.getHero(game.getPlayerInTurn() == Player.FINDUS ? Player.PEDDERSEN : Player.FINDUS);
        opponent.setHealth(opponent.getHealth() - 2);
        return Status.OK;
    }
}
