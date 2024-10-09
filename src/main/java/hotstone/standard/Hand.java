package hotstone.standard;
import java.util.ArrayList;

import hotstone.framework.Hero;
import hotstone.framework.Player;

/**
 * This class represents the players current hand of cards that 
 * they have. 
 */
public class Hand implements Hero {
    private int mana; 
    private int health;
    private boolean isActive;
    private ArrayList<CardImp> hand;
    private Deck deckObj;
    private CardImp[] deck;

    public Hand(Deck deckObj){
        hand = new ArrayList<>();
        this.deckObj= new Deck();
        deckObj.populateDeck();
        deck = deckObj.getDeck();
    }

    /** Get the cost of the card (in mana)
   * for playing the card from the hand to the
   * field.
   *
   * @return cost in mana
   */
    @Override
    public int getMana() {
        return mana;
    }

    /** Get the value of the health of
   * this card
   *
   * @return the health value
   */
    @Override
    public int getHealth() {
        return health; 
    }

    /** Get that active status, only
   * if active is true is the card/minion
   * allowed to attack.
   *
   * @return boolean active state
   */
    @Override
    public boolean isActive() {
        return isActive;
    }


    /** Get the owner of this card
   *
   * @return owner
   */
    @Override
    public Player getOwner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getOwner'");
    }

    @Override
    public String getType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getType'");
    }

    /**
     * @return size of hand 
     */
    public int getLength(){
        return hand.size();
    }

    /**
     * Draws cards for the user, if it is turn one they get  
     * three cards. 
     */
    public void draw(int turn ){
        // Later get turn from gameController. 
        CardImp topCard = null;
        int top = deckObj.getTop();
        if( turn ==1){
            for(int i = 0; i <3; i++){
                topCard = deck[top];
                hand.add(topCard);
                deckObj.incrementTop();
                top = deckObj.getTop();
            }
        }
        else if(top > 0){ // get top later. 
            top = deckObj.getTop();
            topCard = deck[top];
            hand.add(topCard);
            deckObj.incrementTop();
        }  
    }   // Add a limit later to said method. 

    /**
     * Removes a card from the players deck and returns said card
     * @return card. 
     */
    public CardImp play(int cardIndex){
        CardImp played = null;
        if (cardIndex < hand.size() &&  hand.size() != 0){ //Forces only valid card draws.  
            played = hand.get(cardIndex);
            hand.remove(cardIndex);
        }
        return played; 
    }
}
