package hotstone.framework;

/** Makes a deck for a given player. 
 * 
 */
public interface Deck {

    public Card draw() throws CardNotFoundException;
    public int size();

    public class CardNotFoundException extends Exception {
        @Override
        public String getMessage() {
            return "Card not found";
        }
    }
}

