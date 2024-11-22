package hotstone.standard;

import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;

public class StandardDeck implements Deck {
    protected Stack<Card> cards;
     //Any subclass can modify their cards, but all decks have cards hence protected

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
