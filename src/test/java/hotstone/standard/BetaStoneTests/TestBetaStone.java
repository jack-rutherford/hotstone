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
import hotstone.main.betaImp.BetaGameBuilder;
import hotstone.main.betaImp.BetaWinChecker;
import hotstone.standard.CardImpl;
import hotstone.standard.StandardHotStoneGame;


public class TestBetaStone {
    private Game game;
    private BetaWinChecker winChecker;

    @BeforeEach
    public void setUp() throws CardNotFoundException {
        winChecker = new BetaWinChecker();
        game = new StandardHotStoneGame(new BetaGameBuilder());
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
    }
}