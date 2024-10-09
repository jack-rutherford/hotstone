package hotstone.main;

import hotstone.framework.Card;
import hotstone.framework.Player;

/** 
 * Constructs the defintion of what a card should be. 
 * 
*/
public class CardImp implements Card{

    private String name; 
    private int manaCost; 
    private int attack;
    private int health;
    private boolean isActive;
    private boolean isAlive;
    
    public CardImp(String name,int manaCost, int attack, int health){
        this.name = name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health;
        isActive = false;
        isAlive = true; 
    }


    /** Get the name of the card.
   *
   * @return the name
   */
    @Override
    public String getName() {
        return name;
    }

    /** Get the cost of the card (in mana)
   * for playing the card from the hand to the
   * field.
   *
   * @return cost in mana
   */
    @Override
    public int getManaCost() {
        return manaCost;
    }


    /** Get the value of the attack of this
   * card.
   *
   * @return the attack value
   */
    @Override
    public int getAttack() {
        return attack;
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

    /** Get the alive status, only
     * if the card is alive then can 
     * it be on the board. 
     * @return isAlive
     */
    public boolean isAlive(){
        return isAlive;
    }

    /** Sets the activity of the card. 
     * @isActive is set to true or false.
     */
    public void setIsActive(boolean activity){
        if (activity == true){
            isActive = true;
        }
        else{
            isActive = false;
        }
    }

    /** Changes the health of the card.
     * @health is modify to take damage or get healed.
     */
    public void setHealth(int healthChange){
        health += healthChange;
        if( health <= 0){
            isAlive = false;
            isActive = false;
        }
    }

    // For later use.
    // /** Changes the @attack the card does.
    //  * @attack is modify to give the card more or less attack.
    //  */
    // public void setAttack(int attackchange){
    //     attack += attackchange;
    // } 
}