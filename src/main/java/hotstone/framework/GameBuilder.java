package hotstone.framework;

import hotstone.main.Deck;
import hotstone.main.Hand;

public interface GameBuilder {


    public Hero getPlayer1Hero();
    
    public Hero getPlayer2Hero(); 

    public ElixirCollector getGameManaCollector(); 

    public Hand getStartHand(); 

    public Deck getStartDeck(Player player); 

    public WinChecker getWinChecker(); 



}
