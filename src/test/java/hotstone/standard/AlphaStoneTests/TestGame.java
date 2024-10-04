package hotstone.standard.AlphaStoneTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.standard.*;

public class TestGame {

    private StandardHotStoneGame game; 

    @BeforeEach
    public void setUp() {
        game = new StandardHotStoneGame(); 
    }

    @Test
    public void testEndTurnIncrementsTurn() { 
        int turnBefore = game.getTurnNumber(); 
        game.endTurn(); 
        assertEquals(game.getTurnNumber(),turnBefore + 1 );
    }



}
