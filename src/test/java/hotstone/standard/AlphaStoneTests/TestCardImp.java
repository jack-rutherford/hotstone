package hotstone.standard.AlphaStoneTests;

import hotstone.framework.*;
import hotstone.standard.CardImpl;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hotstone.standard.GameConstants;

public class TestCardImp {
    private CardImpl card;
    private Player player;

    /**
     * Makes a card to be tested on.
     * 
     */
    @BeforeEach
    public void makeCard() {
        card = new CardImpl(GameConstants.UNO_CARD, 1, 1, 1, player);
    }

    /**
     * Checks if the card is active.
     * 
     */
    @Test
    public void isActive() {
        boolean curActivity = card.isActive();
        assertEquals(false, curActivity);

        card.setIsActive(true);
        curActivity = card.isActive();
        assertEquals(true, curActivity);

        card.setIsActive(false);
        curActivity = card.isActive();
        assertEquals(false, curActivity);
    }

    /**
     * This checks that a card dies and is no longer active when the cards
     * health is below zero.
     */
    @Test
    public void diesWhenBelowZero() {
        card.setHealth(-1);
        boolean isAlive = card.isAlive();
        assertEquals(false, isAlive);

        assertEquals(false, card.isActive());
    }
}
