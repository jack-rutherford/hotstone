package hotstone.framework;

import hotstone.framework.Deck.CardNotFoundException;
import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;

public interface GameBuilder {

    public HeroImpl getPlayer1Hero();

    public HeroImpl getPlayer2Hero();

    public ElixirCollector getGameManaCollector();

    public Hand getStartHand(Deck deck) throws CardNotFoundException;

    public Deck getStartDeck(Player player);

    public WinChecker getWinChecker();

}
