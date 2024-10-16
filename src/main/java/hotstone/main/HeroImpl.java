package hotstone.main;

import java.util.HashMap;

import hotstone.framework.Hero;
import hotstone.framework.Player;

public abstract class HeroImpl implements Hero {
    private int mana;
    private int health;
    private boolean active;
    private String type;
    private Player owner;
    private HashMap<String, Integer> powers;

    public HeroImpl(int mana, int health, boolean active, String type, Player owner) {
        this.mana = mana;
        this.health = health;
        this.active = active;
        this.type = type;
        this.owner = owner;
        powers = new HashMap<String, Integer>();
    }

    protected abstract Powers createPower();

    /**
     * Get the amount of mana this hero has available
     * for playing cards to the field.
     *
     * @return amount of mana available
     */
    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    /**
     * Get the value of health of this hero.
     *
     * @return the value of health
     */
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Get the active state of this hero.
     * Only if active is true, is the hero allowed
     * any actions
     * 
     * @return true if the hero is active
     */
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Get the type of the hero. Type is a
     * string value to be open for new hero types.
     * Default hero types are defined in GameConstants.
     *
     * @return the type of hero
     */
    public String getType(){
        return type;
    }

    /**
     * Get the owner of this hero.
     *
     * @return the player having this hero
     */
    public Player getOwner() {
        return owner;
    }

    public void setPower(Powers power, int manaCost){
        powers.put(power.getName(), manaCost);
    }

    public int getPower(String power){
        return powers.get(power);
    }
}
