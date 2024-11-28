package hotstone.main.herotypes;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.CardImpl;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class ItalianChef extends HeroImpl {

    public ItalianChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
    }

    @Override
    public Power createPower() {
        return new Power("Pasta", 
                  "M: (+2,0) to say \"Minion gets (+2,0) on (attack, health)\"",
                  0);
    }

    @Override
    public Status usePower(Game game, Player who) {
        super.usePower(game, who);
        // Power Pasta: M: (+2,0) to say "Minion gets (+2,0) on (attack, health)"
        Iterable<? extends Card> field = game.getField(who);
        ArrayList<Card> myField = new ArrayList<>();
        field.forEach(myField::add);

        if(myField.isEmpty()) {
            return Status.NO_MINIONS_IN_FIELD;
        }

        int rand = ThreadLocalRandom.current().nextInt(myField.size());

        CardImpl myCard = (CardImpl) game.getCardInField(who, rand);
        myCard.setAttack(myCard.getAttack() + 2);

        return Status.OK;
    }

}
