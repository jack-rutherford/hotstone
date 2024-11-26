package hotstone.standard;

import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;

public abstract class HeroImpl implements Hero {
    private int mana;
    private int health;
    private boolean active;
    private String type;
    private Player owner;
    private Power power;

    public HeroImpl(int mana, int health, boolean active, String type, Player owner) {
        this.mana = mana;
        this.health = health;
        this.active = active;
        this.type = type;
        this.owner = owner;
        this.power = createPower();
    }

    protected abstract Power createPower();

    public Status usePower(StandardHotStoneGame game) {
        System.out.println("Standard Power used");
        System.out.println("Name: " + power.getName());
        System.out.println("Description: " + power.getDescription());
        System.out.println("Cost: " + power.getCost());
        return Status.OK;
    }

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
    public String getType() {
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

    public void setPower(Power power) {
        this.power = power;
    }

    public Power getPower() {
        return power;
    }
}
