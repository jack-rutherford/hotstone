package hotstone.standard;
import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.framework.Deck.CardNotFoundException;

/**
 * This class represents the players current hand of cards that 
 * they have. 
 */
public class Hand  {
    private ArrayList<Card> cards;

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

    /**
     * Draws cards for the user, if it is turn one they get  
     * three cards. 
     */
    // public void draw(int turn ){
    //     // Later get turn from gameController. 
    //     Card topCard = null;
    //     if( turn ==1){
    //         for(int i = 0; i <3; i++){
    //             topCard =deck.draw();
    //             hand.addCard(topCard);
    //         }
    //     }
    //     else if(deck.size() >0 && turn > 1){ // get top later. 
    //         topCard =deck.draw();
    //         hand.addCard(topCard);
    //     }  
    // }   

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
        if (cardIndex < cards.size() &&  cards.size() != 0){ //Forces only valid card draws.  
            played = cards.get(cardIndex);
            cards.remove(cardIndex);
        }
        else{ //Card index does not exists.
            throw new CardNotFoundException();
        }
        return played; 
    }
}
