package hotstone.main.herotypes;

import hotstone.framework.Player;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class DanishChef extends HeroImpl{

    public DanishChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
        Power chilli = createPower();
        super.setPower(chilli);
    }

    @Override
    public Power createPower() {
        return new Power("Sovs", 
                  "Field Sovs", 
                  2);
    }
}
