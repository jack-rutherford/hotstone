package hotstone.standard.DeltaStoneTests;


import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Player;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.main.alphaImp.SpanishDeck;
import hotstone.main.danishImp.DishDeck;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestDishDeck {
    private Deck deck;
    private Player player;

    @BeforeEach
    public void makeDeck(){
        player = player.FINDUS;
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
