package hotstone.main.alphaImp;

import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Player;
import hotstone.standard.CardImp;

public class SpanishDeck implements Deck {
    Stack<Card> cards;

    public SpanishDeck(Player player) {
        cards = new Stack<>();
    }

    /*
     * Takes the top value of the card and returns it.
     * Returns @Card
     */
    @Override
    public Card draw() throws CardNotFoundException {
        if (cards.isEmpty()) {
            throw new CardNotFoundException();
        }
        return cards.pop();
    }

    @Override
    public int size() {
        return cards.size();
    }

    
}
