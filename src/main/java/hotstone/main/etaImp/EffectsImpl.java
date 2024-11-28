package hotstone.main.etaImp;

import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Effect;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.StandardHotStoneGame;

public class EffectsImpl implements Effect {

    @Override
    public void healCard(Game game, Player who, int index, int healthGiven) {
        CardImpl card = (CardImpl) game.getCardInHand(who, index);
        card.setHealth(card.getHealth() + healthGiven);
    }

    @Override
    public void damageCard(Game game, Player who, int index, int damageTaken) {
        CardImpl card = (CardImpl) game.getCardInHand(who, index);
        card.setHealth(card.getHealth() - damageTaken);
    }

    @Override
    public void increaseCardDamage(Game game, Player who, int index, int damageBoost) {
        CardImpl card = (CardImpl) game.getCardInHand(who, index);
        card.setAttack(card.getAttack() + damageBoost);
    }

    @Override
    public void killCard(Game game, Player who, int index) {
        CardImpl card = (CardImpl) game.getCardInHand(who, index);
        card.setHealth(0);
    }

    @Override
    public void drawCard(Game game, Player who) throws CardNotFoundException {
        StandardHotStoneGame gameImpl = (StandardHotStoneGame) game;
        gameImpl.drawCard(who);
    }

}
