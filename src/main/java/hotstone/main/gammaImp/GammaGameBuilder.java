package hotstone.main.gammaImp;

import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.ElixirCollector;
import hotstone.framework.GameBuilder;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;
import hotstone.main.alphaImp.AlphaElixirCollector;
import hotstone.main.alphaImp.AlphaWinChecker;
import hotstone.main.alphaImp.SpanishDeck;
import hotstone.main.herotypes.DanishChef;
import hotstone.main.herotypes.ThaiChef;
import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;

public class GammaGameBuilder implements GameBuilder {

    @Override
    public HeroImpl getPlayer1Hero() {
        return new ThaiChef(3, 10, false, "type", Player.FINDUS);
    }

    @Override
    public HeroImpl getPlayer2Hero() {
        return new DanishChef(3, 10, false, "type", Player.PEDDERSEN);
    }

    @Override
    public ElixirCollector getGameManaCollector() {
        return new AlphaElixirCollector();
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
        return new AlphaWinChecker();
    }

}
