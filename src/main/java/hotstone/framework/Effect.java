package hotstone.framework;

import hotstone.framework.Deck.CardNotFoundException;

public interface Effect {

    enum EffectType {
        HEAL, DAMAGE, INCREASE_DAMAGE, KILL, DRAW
    }

    public void healCard(Game game, Player who,int index,int healthGiven);
    public void damageCard(Game game, Player who, int index, int damageTaken);
    public void increaseCardDamage(Game game, Player who,int index,int damageBoost);
    public void killCard(Game game, Player who,int index);
    public void drawCard(Game game, Player who) throws CardNotFoundException;
} 
