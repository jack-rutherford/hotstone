package hotstone.standard.AlphaStoneTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.ElixirCollector;
import hotstone.framework.GameBuilder;
import hotstone.framework.WinChecker;
import hotstone.main.HeroImpl;
import hotstone.standard.*;

public class TestGame {

    private StandardHotStoneGame game;

    @BeforeEach
    public void setUp() throws Exception {
        GameBuilder gameBuilder = new AlphaGameBuilder();
        game = new StandardHotStoneGame(gameBuilder);
    }

    @Test
    public void testEndTurnIncrementsTurn() {
        // this is a new Game, right? So we know it should be turn 1
        int turnBefore = game.getTurnNumber();
        game.endTurn();
        assertEquals(game.getTurnNumber(), turnBefore + 1);
    }

}
