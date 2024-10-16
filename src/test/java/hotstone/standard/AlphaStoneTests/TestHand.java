package hotstone.standard.AlphaStoneTests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.main.Deck;
import hotstone.main.Hand;

public class TestHand {
    private Hand hand;
    private Deck deckObj;
    private int handLength;
    /** Makes a hand 
     * 
     */
    @BeforeEach
    public void makeHand(){
        deckObj = new Deck();
        // hand = new Hand(deckObj);
        handLength = 0;
    }

    /**
     * Checks that three cards are drawn for turn 1. 
     */
    @Test
    public void turnOne(){
        hand.draw(1);
        handLength = hand.getLength();
        assertEquals(3, handLength);
        //Checks that one card is drawn for any turn other than turn 1.
        hand.draw(2);
        handLength = hand.getLength();
        assertEquals(4, handLength);

        //Checks that play card reduces the count of a players card by one. 
        hand.play(3);
        handLength = hand.getLength();
        assertEquals(3, handLength);
    }


    /**
     * Checks what happens a player draws a card that is out of bounds.
     */
    @Test
    public void overDraw(){
        hand.play(10);
        hand.play(-50);
    }

    /**
     * Checks what happens when a hard is draw many times
     */
    @Test 
    public void overDrawn(){
        for (int i = 0 ; i < 10; i++){
            hand.play(0);
        }
    }

}
