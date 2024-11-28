package hotstone.standard.BetaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.main.betaImp.BetaGameBuilder;
import hotstone.standard.StandardHotStoneGame;

public class DeckDeplationTest {
    
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new StandardHotStoneGame(new BetaGameBuilder());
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
