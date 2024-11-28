package hotstone.standard;
import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.Deck.CardNotFoundException;

/**
 * This class represents the players current hand of cards that 
 * they have. 
 */

public class Hand  {
    private final ArrayList<Card> cards;

    public Hand(){
        cards = new ArrayList<>();
    }

    /**
     * @return size of hand 
     */
    public int size(){
        return cards.size();
    }

    /**
     * 
     * @param card
     */
    public Iterable<? extends Card> getCards(){
        return new ArrayList<>(cards);
    }

    /*
     * Adds card.
     */
    public void addCard(Card card){
        cards.add(card);
    }

    /*
     * Checks for a card for a given index.
     */
    public Card peekCard(int cardIndex) throws CardNotFoundException{
        if( cardIndex <0 || cardIndex >cards.size()-1){
            throw new CardNotFoundException();
        }
        return cards.get(cardIndex);
    }

    /**
     * Removes a card from the players deck and returns said card
     * @return card. 
     */
    public Card takeCard(int cardIndex)throws CardNotFoundException{
        Card played = null;
        if (cardIndex < cards.size() &&  !cards.isEmpty()){ //Forces only valid card draws.  
            played = cards.get(cardIndex);
            cards.remove(cardIndex);
        }
        else{ //Card index does not exists.
            throw new CardNotFoundException();
        }
        return played; 
    }

    
    public int findCard(Card card){
        for(int i =0;i <cards.size(); i++){
            if(card.getName().equals(cards.get(i).getName())){
                return i;
            }
        }
        return -1; 
    }
}
