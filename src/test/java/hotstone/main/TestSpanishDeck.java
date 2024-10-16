/**
 * Test for the deck class.
 */

package hotstone.main;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.main.Deck;
import hotstone.main.Deck.CardNotFoundException;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import hotstone.framework.Game;
public class TestSpanishDeck {
    private Deck deck;

    /**
     *@deck is made
     */
    @BeforeEach
    public void makeDeck(){
        deck = new SpanishDeck();
    }

    @Test
    public void testInitialState() throws  Exception {
        assertThat(deck.size(), is(7));
        assertCard(deck.draw(), "Uno",1,1,1);
        assertCard(deck.draw(), "Dos",2,2,2);
        assertCard(deck.draw(), "Tres", 3, 3, 3);
        assertCard(deck.draw(), "Cuatro", 2, 3, 1);
        assertCard(deck.draw(), "Cinco", 3, 5, 1);
        assertCard(deck.draw(), "Seis", 2, 1, 3);
        assertCard(deck.draw(), "Siete", 3, 2,4);
    }

    /*
     * Throws this 
     */
    @Test 
    public void testEmptyDeck() throws Exception {
        while(deck.size() > 0) {
            deck.draw();
        }
        assertThat(deck.size(),is(0));
        assertThrows(CardNotFoundException.class, () -> {
            deck.draw();
        });

    }

    void assertCard(Card card, String name, int mana, int attack, int health) {
        assertThat(card.getName(), is(name));
        assertThat(card.getManaCost(), is(mana));
        assertThat(card.getAttack(), is(attack));
        assertThat(card.getHealth(), is(health));
    }
}
