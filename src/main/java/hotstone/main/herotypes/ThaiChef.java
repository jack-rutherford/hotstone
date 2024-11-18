package hotstone.main.herotypes;

import hotstone.framework.Player;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class ThaiChef extends HeroImpl{

    public ThaiChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
        Power chili = createPower();
        super.setPower(chili);
    }

    @Override
    public Power createPower() {
        return new Power("Chili", 
                  "Opp H: (0,-2) to say “opponent hero suffer (0,-2) on (mana, health)”",
                  2);
    }
}
