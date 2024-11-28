package hotstone.standard.AlphaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.GameConstants;
import hotstone.standard.Hand;

public class TestHand {
    private Hand hand;
    private Player player;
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

    public CardImpl emptyCard() {
        return new CardImpl("", 0, 0, 0, null);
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

        Card peekedCard0 = hand.peekCard(0);
        assertThat(peekedCard0, is(newCard));
        
        Card peekedCard1 = hand.peekCard(1);
        assertThat(peekedCard1, is(otherCard));
    }

    @Test
    public void testForExceptionForBadIndex() throws CardNotFoundException {
        hand.addCard(emptyCard());
        CardNotFoundException exception = assertThrows(CardNotFoundException.class, () -> {
            hand.peekCard(5);
        });
        assertThat(exception.getMessage(), is("Card not found"));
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
        CardNotFoundException exception = assertThrows(CardNotFoundException.class, () -> {
            hand.takeCard(5);
        });
        assertThat(exception.getMessage(), is("Card not found"));
    }


    @Test 
    public void testCardFound(){
        Card siete = new CardImpl(GameConstants.SIETE_CARD, 3, 2, 4, player);
        hand.addCard(new CardImpl(GameConstants.SIETE_CARD, 3, 2, 4, player));
        hand.addCard(new CardImpl(GameConstants.SEIS_CARD, 2, 1, 3, player));
        hand.addCard(new CardImpl(GameConstants.CINCO_CARD, 3, 5, 1, player));

        Card Seis = new CardImpl(GameConstants.SEIS_CARD, 2, 1, 3, player);
        assertThat(hand.findCard(siete), is(0));
        assertThat(hand.findCard(Seis), is(1));

        Card Cinco = new CardImpl(GameConstants.CINCO_CARD, 3, 5, 1, player);
        assertThat(hand.findCard(Cinco), is(2));
        // cards.push(new CardImp("Cuatro", 2, 3, 1, player));
        // cards.push(new CardImp("Tres", 3, 3, 3, player));
        // cards.push(new CardImp("Dos", 2, 2, 2, player));
        // cards.push(new CardImp("Uno", 1, 1, 1, player));
    }

    @Test void testCardNotFound(){
        hand.addCard(new CardImpl(GameConstants.SIETE_CARD, 3, 2, 4, player));
        hand.addCard(new CardImpl(GameConstants.SEIS_CARD, 2, 1, 3, player));
        hand.addCard(new CardImpl(GameConstants.CINCO_CARD, 3, 5, 1, player));
        Card uno = new CardImpl(GameConstants.UNO_CARD, 1, 1, 1, player);
        assertThat(hand.findCard(uno), is(-1));
    }
}
