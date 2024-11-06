package hotstone.main.betaImp;

import hotstone.framework.Deck;
import hotstone.framework.ElixirCollector;
import hotstone.framework.GameBuilder;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.main.alphaImp.SpanishDeck;
import hotstone.main.herotypes.Baby;
import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;

public class BetaGameBuilder implements GameBuilder {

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
        return new BetaElixirCollector();
    }

    @Override
    public Hand getStartHand(Deck deck) throws CardNotFoundException{
        Hand hand = new Hand();
        hand.addCard(deck.draw());
        hand.addCard(deck.draw());
        hand.addCard(deck.draw());
        return hand;
    }

    @Override
    public Deck getStartDeck(Player player) {
        return new SpanishDeck(player);
    }

    @Override
    public WinChecker getWinChecker() {
        return new BetaWinChecker();
    }

}
