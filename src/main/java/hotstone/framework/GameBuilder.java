package hotstone.framework;

import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;

public interface GameBuilder {

    public HeroImpl getPlayer1Hero();

    public HeroImpl getPlayer2Hero();

    public ElixirCollector getGameManaCollector();

    public Hand getStartHand(Deck deck);

    public Deck getStartDeck(Player player);

    public WinChecker getWinChecker();

}
