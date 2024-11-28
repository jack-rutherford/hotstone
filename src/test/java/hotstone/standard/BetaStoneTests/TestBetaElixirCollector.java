package hotstone.standard.BetaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Game;
import hotstone.main.betaImp.BetaElixirCollector;
import hotstone.main.betaImp.BetaGameBuilder;
import hotstone.standard.StandardHotStoneGame;

public class TestBetaElixirCollector {

    private BetaElixirCollector elixirCollector;
    private Game game;

    @BeforeEach
    public void setUp() {
        elixirCollector = new BetaElixirCollector();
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
    public void testManaPerTurn(){
        // TODO: Implement test for mana per turn, test that mana is set correctly for each turn as we go through the game
    }
    
}
