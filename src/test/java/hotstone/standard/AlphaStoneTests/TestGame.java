package hotstone.standard.AlphaStoneTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.GameBuilder;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.standard.StandardHotStoneGame;

public class TestGame {

    private StandardHotStoneGame game; 

    @BeforeEach
    public void setUp() {
        GameBuilder AlphaGameBuilder = new AlphaGameBuilder();
        game = new StandardHotStoneGame(AlphaGameBuilder); 
    }

    @Test
    public void testEndTurnIncrementsTurn() { 
        int turnBefore = game.getTurnNumber(); 
        game.endTurn(); 
        assertEquals(game.getTurnNumber(),turnBefore + 1 );
    }



}
