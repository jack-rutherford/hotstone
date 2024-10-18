package hotstone.standard;

import hotstone.framework.ElixirCollector;
import hotstone.framework.GameBuilder;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;
import hotstone.main.*;
import hotstone.main.herotypes.Baby;

public class AlphaGameBuilder implements GameBuilder {

    @Override
    public HeroImpl getPlayer1Hero() {
        return new Baby(3, 10, false, "type", Player.FINDUS);
    }

    @Override
    public HeroImpl getPlayer2Hero() {
        return new Baby(3, 10, false, "type", Player.PEDDERSEN);
    }

    @Override
    public ElixirCollector getGameManaCollector() {
        return (ElixirCollector) new AlphaElixirCollector();
    }

    @Override
    public Hand getStartHand() {
        return null;
    }

    @Override
    public Deck getStartDeck(Player player) {
        return new SpanishDeck(player);
    }

    @Override
    public WinChecker getWinChecker() {
        return new AlphaWinChecker();
    }

}
