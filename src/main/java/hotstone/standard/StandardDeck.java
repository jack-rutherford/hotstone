package hotstone.standard;

import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;

public class StandardDeck implements Deck {
    Stack<Card> cards;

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
