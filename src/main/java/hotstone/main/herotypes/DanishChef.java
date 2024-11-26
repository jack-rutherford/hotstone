package hotstone.main.herotypes;

import hotstone.framework.Card;

import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.CardImpl;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;
import hotstone.standard.StandardHotStoneGame;

public class DanishChef extends HeroImpl{

    public DanishChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
    }

    @Override
    public Power createPower() {
        return new Power("Sovs", 
                  "Field Sovs", 
                  2);
    }

    @Override
    public Status usePower(StandardHotStoneGame game) {
        super.usePower(game);
        // The danish chefs power will field a special minion "Sovs" of value (attack, health) = (1, 1).
        Iterable<? extends Card> cards = game.getField(getOwner());
        for (Card card : cards) {
            if (card.getName().equals("Sovs")) {
                System.out.println("Sovs already in play");
                return Status.INVALID;
            }
        }
        Card sovs = new CardImpl("Sovs", 2, 1, 1, getOwner(), true);
        Status status = game.playCard(getOwner(), sovs);
        return status;
    }

}
