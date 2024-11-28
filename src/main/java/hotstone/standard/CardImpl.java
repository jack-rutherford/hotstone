package hotstone.standard;

import hotstone.framework.Card;
import hotstone.framework.Player;
import lombok.Getter;
import lombok.Setter;

/**
 * Constructs the defintion of what a card should be.
 * 
 */
public class CardImpl implements Card {

    @Getter private final String name;
    @Getter @Setter private int manaCost;
    @Getter @Setter private int attack;
    @Getter private int health;
    @Getter private boolean isActive;
    @Getter private boolean isAlive;
    @Getter private final boolean isPowerCard;
    @Getter private Player owner;

    private final int MAX_HEALTH;

    public CardImpl(String name, int manaCost, int attack, int health, Player owner) {
        this.name = name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health;
        this.owner = owner;
        isPowerCard = false;
        isActive = false;
        isAlive = true;
        MAX_HEALTH = health;
    }

    public CardImpl(String name, int manaCost, int attack, int health, Player owner, boolean powerCard) {
        this.name = name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health;
        this.owner = owner;
        this.isPowerCard = powerCard;
        isActive = false;
        isAlive = true;
        MAX_HEALTH = health;
    }

    /**
     * Sets the activity of the card.
     * 
     * @isActive is set to true or false.
     */
    public void setIsActive(boolean activity) {
        isActive = activity == true;
    }

    /**
     * Changes the health of the card.
     * 
     * @health is modify to take damage or get healed.
     */
    public void setHealth(int healthChange) {
        // Make it so that health can't go above MAX_HEALTH
        health = Math.min(MAX_HEALTH, health + healthChange);

        if (health <= 0) {
            isAlive = false;
            isActive = false;
        }
    }

}