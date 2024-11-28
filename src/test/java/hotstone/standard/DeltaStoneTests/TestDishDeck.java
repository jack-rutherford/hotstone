package hotstone.standard.DeltaStoneTests;


import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Player;
import hotstone.main.deltaImp.DishDeck;

public class TestDishDeck {
    private Deck deck;
    private Player player;

    @BeforeEach
    public void makeDeck(){
        player = Player.FINDUS;
        deck = new DishDeck(player);
    }

    @Test
    public void is24(){
        assertThat(deck.size(), is(24));
    }

    @Test 
    public void firstCardIsOneMana() throws CardNotFoundException{
        Card topCard = deck.draw();
        assertThat(topCard.getManaCost(), is(1));
    }

    @Test 
    public void secondCardIsTwoOrLessMana() throws CardNotFoundException {
         deck.draw();  
         Card secondCard = deck.draw(); 
        assertTrue(secondCard.getManaCost() <=2);
        }

    @Test 
    public void thirdCardIsFourOrLessMan() throws CardNotFoundException{
        deck.draw(); deck.draw();
        Card thirdCard = deck.draw();
        assertTrue(thirdCard.getManaCost() <=4);
    }
}
