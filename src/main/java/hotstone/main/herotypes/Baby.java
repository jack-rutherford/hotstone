package hotstone.main.herotypes;

import hotstone.framework.Player;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class Baby extends HeroImpl{

    public Baby(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
        Power cute = createPower();
        super.setPower(cute);
    }

    @Override
    public Power createPower() {
        return new Power("Cute", "Cute", 2);
    }
}
