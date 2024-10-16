package hotstone.main;
import java.util.ArrayList;

import hotstone.framework.Card;
import hotstone.main.Deck.CardNotFoundException;

/**
 * This class represents the players current hand of cards that 
 * they have. 
 */
public class Hand  {
    private ArrayList<Card> hand;

    public Hand(){
        hand = new ArrayList<>();
    }

    /**
     * @return size of hand 
     */
    public int size(){
        return hand.size();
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
        hand.add(card);
    }

    /*
     * Checks for a card for a given index.
     */
    public Card peekCard(int cardIndex) throws CardNotFoundException{
        if( cardIndex <0 || cardIndex >hand.size()-1){
            throw new CardNotFoundException();
        }
        return hand.get(cardIndex);
    }

    /**
     * Removes a card from the players deck and returns said card
     * @return card. 
     */
    public Card takeCard(int cardIndex)throws CardNotFoundException{
        Card played = null;
        if (cardIndex < hand.size() &&  hand.size() != 0){ //Forces only valid card draws.  
            played = hand.get(cardIndex);
            hand.remove(cardIndex);
        }
        else{ //Card index does not exists.
            throw new CardNotFoundException();
        }
        return played; 
    }
}
