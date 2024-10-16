package hotstone.main.herotypes;

import hotstone.framework.Player;
import hotstone.main.HeroImpl;
import hotstone.main.Powers;

public class Baby extends HeroImpl{

    public Baby(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
        super.setPower(createPower(), 2);
    }

    @Override
    public Powers createPower() {
        return new Powers("Cute", "Cute");
    }
}
