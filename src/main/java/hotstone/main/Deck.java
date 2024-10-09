package hotstone.main;

import hotstone.framework.Hero;
import hotstone.framework.Player;

/** Makes a deck for a given player. 
 * 
 */
public class Deck implements Hero{

    private int mana; 
    private int health;
    private boolean isActive;
    private CardImp[] deck;
    private int top; 

    public Deck(){
        deck = new CardImp[7];
        top = deck.length-1;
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
    
    /** Gets the top 
     * 
     * @return top
     */
    public int getTop(){
        return top;
    }

    /** Gets the deck of the card. 
     * 
     * @param deck
     */
    public CardImp[] getDeck(){
        return deck;
    }


    /**
     * 
     * Adds seven cards to @param deck.
     */
    public void populateDeck(){
        CardImp siete = new CardImp("Siete", 3, 2,4);
        CardImp seis = new CardImp("Seis", 2, 1, 3);
        CardImp cinco = new CardImp("Cinco", 3, 5, 1);
        CardImp cuatro = new CardImp("Cuatro", 2, 3, 1);
        CardImp tres = new CardImp("Tres", 3, 3, 3);
        CardImp dos = new CardImp("Dos", 2, 2, 2);
        CardImp uno = new CardImp("Uno", 1, 1, 1);

        deck[0] = siete;
        deck[1] = seis;
        deck[2]= cinco;
        deck[3]=cuatro;
        deck[4]= tres;
        deck[5] = dos;
        deck[6] = uno;
    }


    /**
     * 
     * prints out all values of @param deck in
     * descending order. 
     */
    public void displayDeck(){
        for(int i = deck.length-1; i >= 0; i--){
            CardImp currentCard = deck[i];
            System.out.println("name: " + currentCard.getName() + " mana cost: " + 
            currentCard.getManaCost() + " attack: " + currentCard.getAttack() +
            " health: " + currentCard.getHealth());
        }
    }

    /**
     * @top is deincremented by one.
     */
    public void incrementTop(){
        if (top > 0){
            top --;
        }
    }
}
