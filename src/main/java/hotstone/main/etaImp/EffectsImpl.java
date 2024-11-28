package hotstone.main.etaImp;

import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Effect;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;

public class EffectsImpl implements Effect {

    public void healCard(Game game, Player who,int index,int healthGiven){
        CardImpl card = (CardImpl) game.getCardInHand(who, index);
        card.setHealth(card.getHealth() + healthGiven);
        
    }

    @Override
    public void damageCard(Game game, Player who, int index, int damageTaken) {
        Hero hero = game.getHero(who);
        
    }

    @Override
    public void increaseCardDamage(Game game, Player who, int index, int damageBoost) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'increaseCardDamage'");
    }

    @Override
    public void killCard(Game game, Player who, int index) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'killCard'");
    }

    @Override
    public void drawCard(Game game, Player who) throws CardNotFoundException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'drawCard'");
    }
    
}
