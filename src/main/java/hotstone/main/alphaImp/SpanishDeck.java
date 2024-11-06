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
        cards.push(new CardImp("Siete", 3, 2, 4, player));
        cards.push(new CardImp("Seis", 2, 1, 3, player));
        cards.push(new CardImp("Cinco", 3, 5, 1, player));
        cards.push(new CardImp("Cuatro", 2, 3, 1, player));
        cards.push(new CardImp("Tres", 3, 3, 3, player));
        cards.push(new CardImp("Dos", 2, 2, 2, player));
        cards.push(new CardImp("Uno", 1, 1, 1, player));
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
