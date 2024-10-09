/**
 * Test for the deck class.
 */

package hotstone.standard.AlphaStoneTests;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.main.Deck;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import hotstone.framework.Game;
public class TestDeck {
    private Deck deck;

    /**
     *@deck is made
     */
    @BeforeEach
    public void makeDeck(){
        deck = new Deck();
    }

    /**
     * @deck is printed out
     */
    public void printDeck(){
        deck.displayDeck();
    }

    /** Gets orginal value of top.
     * @top value
     */
    @Test 
    public void orginalTopValue(){
        int top = deck.getTop();
        assertEquals(6, top);
    }

    /** Gets orginal value of top.
     * @top value
     */
    @Test 
    public void incrementTop(){
        deck.incrementTop();
        int top = deck.getTop();
        assertEquals(5, top);

        // amount of value for it to pop.
        for (int i =0; i < 6; i++){
            deck.incrementTop();
        }
        top = deck.getTop();
        assertEquals(0, top);
    }

}
