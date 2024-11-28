package hotstone.standard.BetaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.main.betaImp.BetaElixirCollector;
import hotstone.main.betaImp.BetaGameBuilder;
import hotstone.main.betaImp.BetaWinChecker;
import hotstone.standard.CardImpl;
import hotstone.standard.StandardHotStoneGame;


public class TestBetaStone {
    private Game game;
    private BetaElixirCollector elixirCollector;
    private BetaWinChecker winChecker;

    @BeforeEach
    public void setUp() throws CardNotFoundException {
        elixirCollector = new BetaElixirCollector();
        winChecker = new BetaWinChecker();
        game = new StandardHotStoneGame(new BetaGameBuilder());
    }

    @Test
    public void testSetManaForTurn() {
        assertThat(elixirCollector.setManaForTurn(1), is(1));
        assertThat(elixirCollector.setManaForTurn(2), is(1));
        assertThat(elixirCollector.setManaForTurn(3), is(2));
        assertThat(elixirCollector.setManaForTurn(4), is(2));
        assertThat(elixirCollector.setManaForTurn(5), is(3));
        assertThat(elixirCollector.setManaForTurn(6), is(3));
        assertThat(elixirCollector.setManaForTurn(7), is(4));
    }

    @Test
    public void testGetOpponent() { 
        assertThat(Player.values()[Player.FINDUS.ordinal() * -1 + 1], is(Player.PEDDERSEN));
        assertThat(Player.values()[Player.PEDDERSEN.ordinal() * -1 + 1], is(Player.FINDUS));
    }

    @Test
    public void testGetWinner() {
        Hero heroBeingAttacked = game.getHero(Player.FINDUS);
        Card fakeAttacker = new CardImpl("FakeAttacker", 1, 5, 1, Player.PEDDERSEN);

        // Simulate setting hero health by reducing health through attacks or other means
        assertThat(heroBeingAttacked.getHealth(), is(10));
        game.attackHero(Player.PEDDERSEN, fakeAttacker); // Assuming null attack reduces health
        assertThat(heroBeingAttacked.getHealth(), is(5));
        game.attackHero(Player.PEDDERSEN, fakeAttacker); // Assuming null attack reduces health
        assertThat(winChecker.getWinner(game), is(Player.PEDDERSEN));


        /* 
        // Reset health for testing
        while (game.getHero(Player.FINDUS).getHealth() < 10) {
            game.usePower(Player.FINDUS); // Assuming usePower increases health
        }
        while (game.getHero(Player.PEDDERSEN).getHealth() > 0) {
            game.attackHero(Player.FINDUS, null); // Assuming null attack reduces health
        }
        assertThat(winChecker.getWinner(game), is(Player.FINDUS));

        // Reset health for testing
        while (game.getHero(Player.FINDUS).getHealth() < 10) {
            game.usePower(Player.FINDUS); // Assuming usePower increases health
        }
        while (game.getHero(Player.PEDDERSEN).getHealth() < 10) {
            game.usePower(Player.PEDDERSEN); // Assuming usePower increases health
        }
        assertThat(winChecker.getWinner(game), is(nullValue()));

        */
    }

    @Test
    public void testDeckDepletion() {
        // Deplete the deck
        // Deck findusesDeck = game.getDeck(Player.FINDUS);
        while (game.getDeckSize(Player.FINDUS) > 0) {
            game.endTurn();
        }

        int initialHealth = game.getHero(Player.FINDUS).getHealth();
        if (game.getDeckSize(Player.FINDUS) == 0) {
            game.endTurn(); 
            game.endTurn();// Increment the turn (twice) to make findus draw a card and take 2 damage
        }
        assertThat(game.getHero(Player.FINDUS).getHealth(), is(initialHealth - 2));
    }
}