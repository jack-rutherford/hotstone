package hotstone.standard;

import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import lombok.Getter;
import lombok.Setter;

/**
 * Constructs the definition of what a hero should be.
 * 
 * (Mana, Health) for when the parentheses syntax is used. e.g. (2, 30) would be a hero with 2 mana and 30 health.
 */
public abstract class HeroImpl implements Hero {
    @Getter
    @Setter
    private int mana;
    @Getter
    private int health;
    @Getter
    @Setter
    private boolean active;
    @Getter
    private final String type;
    @Getter
    private final Player owner;
    @Getter
    @Setter
    private Power power;

    public HeroImpl(int mana, int health, boolean active, String type, Player owner) {
        this.mana = mana;
        this.health = health;
        this.active = active;
        this.type = type;
        this.owner = owner;
        initializePower();
    }

    public final void initializePower() {
        this.power = createPower();
    }

    protected abstract Power createPower();

    /**
     * Set the health of the hero
     * Don't allow health to go over the game constant max health
     * 
     * @param health
     */
    public void setHealth(int health) {
        if (health > GameConstants.HERO_MAX_HEALTH) {
            this.health = GameConstants.HERO_MAX_HEALTH;
        } else {
            this.health = health;
        }
    }

    public Status usePower(Game game, Player who) {
        System.out.println("Power used");
        System.out.println("Name: " + power.getName());
        System.out.println("Description: " + power.getDescription());
        System.out.println("Cost: " + GameConstants.HERO_POWER_COST);
        return Status.OK;
    }

}
