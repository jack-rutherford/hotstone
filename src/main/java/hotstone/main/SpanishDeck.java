package hotstone.main;

import java.util.Stack;

import hotstone.framework.Card;

public class SpanishDeck implements Deck{
    Stack<Card> cards;
    public SpanishDeck(){
        cards = new Stack<>();
        cards.push(new CardImp("Siete", 3, 2,4));
        cards.push(new CardImp("Seis", 2, 1, 3));
        cards.push(new CardImp("Cinco", 3, 5, 1));
        cards.push(new CardImp("Cuatro", 2, 3, 1));
        cards.push(new CardImp("Tres", 3, 3, 3));
        cards.push(new CardImp("Dos", 2, 2, 2));
        cards.push(new CardImp("Uno", 1, 1, 1));
    }

    /* Takes the top value of the card and returns it.
     * Returns @Card
     */
    @Override
    public Card draw() throws CardNotFoundException {
        if(cards.isEmpty()){
            throw new CardNotFoundException();
        }
        return cards.pop();
    }

    @Override
    public int size() {
       return cards.size();
    }

}
