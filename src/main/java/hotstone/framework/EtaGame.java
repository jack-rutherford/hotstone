package hotstone.framework;

import hotstone.framework.Deck.CardNotFoundException;

public interface EtaGame {

    public void healCard(Player who,int index,int healthGiven);
    public void damageCard(Player who, int index, int damageTaken);
    public void increaseCardDamage(Player who,int index,int damageBoost);
    public void killCard(Player who,int index);
    public void drawCard(Player who) throws CardNotFoundException;
} 
