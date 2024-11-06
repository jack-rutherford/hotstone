package hotstone.standard.AlphaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import hotstone.framework.Card;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.standard.CardImp;
import hotstone.standard.Hand;

public class TestHand {
    private Hand hand;

    /**
     * Makes a hand
     * 
     */
    @BeforeEach
    public void makeHand() {
        hand = new Hand();
    }

    @Test
    public void testEmptyHandSize() {
        assertThat(hand.size(), is(0));
    }

    public CardImp emptyCard() {
        return new CardImp("", 0, 0, 0, null);
    }

    @Test
    public void testSizeWithCards() throws CardNotFoundException {
        hand.addCard(emptyCard());
        hand.addCard(emptyCard());
        hand.addCard(emptyCard());
        hand.addCard(emptyCard());
        assertThat(hand.size(), is(4));
    }

    @Test
    public void testCanAddCard() throws CardNotFoundException {
        Card newCard = emptyCard();
        hand.addCard(newCard);
        Card otherCard = emptyCard();
        hand.addCard(otherCard);
        assertThat(hand.peekCard(0), is(newCard));
        assertThat(hand.peekCard(1), is(otherCard));
    }

    @Test
    public void testForExceptionForBadIndex() throws CardNotFoundException {
        hand.addCard(emptyCard());
        assertThrows(CardNotFoundException.class, () -> {
            hand.peekCard(5);
        });
    }

    @Test
    public void testCanTakeCard() throws CardNotFoundException {
        Card newCard = emptyCard();
        hand.addCard(newCard);
        assertThat(hand.takeCard(0), is(newCard));
        assertThat(hand.size(), is(0));
    }

    @Test
    public void testTakeCardExceptionForBadIndex() throws CardNotFoundException {
        hand.addCard(emptyCard());
        assertThrows(CardNotFoundException.class, () -> {
            hand.takeCard(5);
        });
    }


    @Test 
    public void testCardFound(){
        
    }

    @Test void testCardNotFound(){
        
    }
}
