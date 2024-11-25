package hotstone.main.betaImp;

import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.ElixirCollector;
import hotstone.framework.GameBuilder;
import hotstone.framework.Player;
import hotstone.framework.WinChecker;
import hotstone.main.alphaImp.SpanishDeck;
import hotstone.main.herotypes.Baby;
import hotstone.standard.Hand;
import hotstone.standard.HeroImpl;
import hotstone.standard.StandardDeck;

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
    public Hand getStartHand(Deck deck){
        Hand hand = new Hand();
        try { 
        hand.addCard(deck.draw());
        hand.addCard(deck.draw());
        hand.addCard(deck.draw());
        } catch ( CardNotFoundException e)  { 
            System.out.println("Catastrophic Failure, we are all going to DIE!");
        }
        return hand;
    }

    @Override
    public StandardDeck getStartDeck(Player player) {
        return new SpanishDeck(player);
    }

    @Override
    public WinChecker getWinChecker() {
        return new BetaWinChecker();
    }

}
