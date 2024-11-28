package hotstone.framework;

import hotstone.framework.Deck.CardNotFoundException;

/** Makes a deck for a given player. 
 * 
 */
public interface Deck {

    public Card draw() throws CardNotFoundException;
    public int size();

    public class CardNotFoundException extends Exception {
    }
}

