/**
 * Test for the deck class.
 */

package hotstone.standard.AlphaStoneTests;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Player;
import hotstone.main.alphaImp.SpanishDeck;
public class TestSpanishDeck {
    private Deck deck;
    private Player player;
    /**
     *@deck is made
     */
    @BeforeEach
    public void makeDeck(){
        player = Player.FINDUS;
        deck = new SpanishDeck(player);
    }

    @Test
    public void testInitialState() throws  Exception {
        assertThat(deck.size(), is(7));
        assertCard(deck.draw(), "Uno",1,1,1,player);
        assertCard(deck.draw(), "Dos",2,2,2,player);
        assertCard(deck.draw(), "Tres", 3, 3, 3,player);
        assertCard(deck.draw(), "Cuatro", 2, 3, 1,player);
        assertCard(deck.draw(), "Cinco", 3, 5, 1,player);
        assertCard(deck.draw(), "Seis", 2, 1, 3,player);
        assertCard(deck.draw(), "Siete", 3, 2,4,player);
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
        CardNotFoundException exception = assertThrows(CardNotFoundException.class, () -> {
            deck.draw();
        });
        assertThat(exception.getMessage(), is("Card not found"));
    }

    void assertCard(Card card, String name, int mana, int attack, int health,Player player ) {
        assertThat(card.getName(), is(name));
        assertThat(card.getManaCost(), is(mana));
        assertThat(card.getAttack(), is(attack));
        assertThat(card.getHealth(), is(health));
        assertThat(card.getOwner(), is(player));
    }
}
