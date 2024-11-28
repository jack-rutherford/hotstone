package hotstone.main.alphaImp;

import java.util.Stack;

import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardDeck;

public class SpanishDeck extends StandardDeck {
    
    public SpanishDeck(Player player) {
        cards = new Stack<>();

        cards.push(new CardImpl(GameConstants.SIETE_CARD, 3, 2, 4, player));
        cards.push(new CardImpl(GameConstants.SEIS_CARD, 2, 1, 3, player));
        cards.push(new CardImpl(GameConstants.CINCO_CARD, 3, 5, 1, player));
        cards.push(new CardImpl(GameConstants.CUATRO_CARD, 2, 3, 1, player));
        cards.push(new CardImpl(GameConstants.TRES_CARD, 3, 3, 3, player));
        cards.push(new CardImpl(GameConstants.DOS_CARD, 2, 2, 2, player));
        cards.push(new CardImpl(GameConstants.UNO_CARD, 1, 1, 1, player));

    }

   
    
}
