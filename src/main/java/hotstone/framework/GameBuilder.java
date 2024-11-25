package hotstone.framework;

import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;
import hotstone.standard.StandardDeck;

public interface GameBuilder {

    public HeroImpl getPlayer1Hero();

    public HeroImpl getPlayer2Hero();

    public ElixirCollector getGameManaCollector();

    public Hand getStartHand(Deck deck);

    public StandardDeck getStartDeck(Player player);

    public WinChecker getWinChecker();

}
