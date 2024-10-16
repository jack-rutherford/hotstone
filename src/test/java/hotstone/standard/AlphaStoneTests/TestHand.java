package hotstone.standard.AlphaStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.main.Deck.CardNotFoundException;
import hotstone.main.Hand;
import hotstone.main.SpanishDeck;

public class TestHand {
    private Hand hand;
    private SpanishDeck spanishDeck;
    /** Makes a hand 
     * 
     */
    @BeforeEach
    public void makeHand(){
        deckObj = new Deck();
        hand = new Hand(deckObj);
        handLength = 0;
    }

    @Test
    public void testEmptyHandSize() {
        assertThat(hand.size(), is(0));
    }
    

    @Test
    public void testFullHandSize() throws CardNotFoundException{
        while(spanishDeck.size()>0){
            hand.addCard(spanishDeck.draw());
        }
        assertThat(hand.size(),is(7));
    }

    @Test
    public void testCanAddCard()throws CardNotFoundException{
        hand.addCard(spanishDeck.draw());
        assertCard(hand.peekCard(0), "Uno",1,1,1);
    }

    @Test
    public void testForExceptionForBadIndex()throws CardNotFoundException{
        hand.addCard(spanishDeck.draw());
        assertThrows(CardNotFoundException.class, () -> {
            hand.peekCard(5);
        });
    }


    @Test
    public void testCanTakeCard()throws CardNotFoundException{
        hand.addCard(spanishDeck.draw());
        assertCard(hand.takeCard(0), "Uno",1,1,1);
        assertThat(hand.size(), is(0));
    }

    @Test
    public void testTakeCardExceptionForBadIndex() throws CardNotFoundException{
        hand.addCard(spanishDeck.draw());
        assertThrows(CardNotFoundException.class, () -> {
            hand.takeCard(5);
        });
    }

    void assertCard(Card card, String name, int mana, int attack, int health) {
        assertThat(card.getName(), is(name));
        assertThat(card.getManaCost(), is(mana));
        assertThat(card.getAttack(), is(attack));
        assertThat(card.getHealth(), is(health));
    }
}
