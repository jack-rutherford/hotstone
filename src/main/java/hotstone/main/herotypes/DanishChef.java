package hotstone.main.herotypes;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.standard.CardImpl;
import hotstone.standard.GameConstants;
import hotstone.standard.HeroImpl;
import hotstone.standard.Power;
import hotstone.standard.StandardHotStoneGame;

public class DanishChef extends HeroImpl{

    public DanishChef(int mana, int health, boolean active, String type, Player owner) {
        super(mana, health, active, type, owner);
    }

    @Override
    public Power createPower() {
        return new Power(GameConstants.SOVS_CARD, 
                  "Field Sovs");
    }

    @Override
    public Status usePower(Game game, Player who) {
        StandardHotStoneGame superGame = (StandardHotStoneGame) game;
        super.usePower(game, who);
        // The danish chefs power will field a special minion "Sovs" of value (attack, health) = (1, 1).
        Card sovs = new CardImpl(GameConstants.SOVS_CARD, 2, 1, 1, getOwner());
        superGame.addCardToHand(who, sovs);
        Status status = game.playCard(getOwner(), sovs);
        return status;
    }

}
