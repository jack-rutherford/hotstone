package hotstone.main.alphaImp;

import java.util.Stack;

import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.StandardDeck;

public class SpanishDeck extends StandardDeck {
    
    public SpanishDeck(Player player) {
        cards = new Stack<>();

        cards.push(new CardImpl("Siete", 3, 2, 4, player));
        cards.push(new CardImpl("Seis", 2, 1, 3, player));
        cards.push(new CardImpl("Cinco", 3, 5, 1, player));
        cards.push(new CardImpl("Cuatro", 2, 3, 1, player));
        cards.push(new CardImpl("Tres", 3, 3, 3, player));
        cards.push(new CardImpl("Dos", 2, 2, 2, player));
        cards.push(new CardImpl("Uno", 1, 1, 1, player));

    }

   
    
}
