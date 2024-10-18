package hotstone.framework;

import hotstone.main.Deck;
import hotstone.main.Deck.CardNotFoundException;
import hotstone.main.Hand;
import hotstone.main.HeroImpl;

public interface GameBuilder {

    public HeroImpl getPlayer1Hero();

    public HeroImpl getPlayer2Hero();

    public ElixirCollector getGameManaCollector();

    public Hand getStartHand(Deck deck) throws CardNotFoundException;

    public Deck getStartDeck(Player player);

    public WinChecker getWinChecker();

}
