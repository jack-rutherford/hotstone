package hotstone.main.herotypes;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.Utility;
import hotstone.standard.CardImpl;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;

public class FrenchChef extends HeroImpl {

    public FrenchChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
    }

    @Override
    protected Power createPower() {
        return new Power("Redwine",
                  "Opp M: (0,-2) to say \"Opponent Minion suffer (0,-2) on (attack, health)\"",
                         2);
    }

    @Override
    public Status usePower(Game game, Player who) {
        super.usePower(game, who);
        // Power Redwine: Opp M: (0,-2)
        Player opponent = Utility.computeOpponent(who);

        // Get the opponents field and change it to an ArrayList so we can get its size
        Iterable<? extends Card> field = game.getField(opponent);
        ArrayList<Card> oppField = new ArrayList<>();
        field.forEach(oppField::add);

        // Return bad status if the opponents field is empty
        if(oppField.isEmpty()) {
            return Status.NO_MINIONS_IN_FIELD;
        }

        // Get a random number between 0 and the size of the opponents field
        int rand = ThreadLocalRandom.current().nextInt(oppField.size());

        // Take two health off of a random minion card of your opponents
        CardImpl oppCard = (CardImpl) game.getCardInField(opponent, rand);
        oppCard.setHealth(oppCard.getHealth() - 2);
        
        return Status.OK;
    }

}
