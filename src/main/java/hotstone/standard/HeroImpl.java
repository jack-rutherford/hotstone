package hotstone.standard;

import javax.annotation.PostConstruct;

import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import lombok.Getter;
import lombok.Setter;

public abstract class HeroImpl implements Hero {
    @Getter @Setter private int mana;
    @Getter @Setter private int health;
    @Getter @Setter private boolean active;
    @Getter private final String type;
    @Getter private final Player owner;
    @Getter @Setter private Power power;

    public HeroImpl(int mana, int health, boolean active, String type, Player owner) {
        this.mana = mana;
        this.health = health;
        this.active = active;
        this.type = type;
        this.owner = owner;
    }

    @PostConstruct
    public void initializePower() {
        this.power = createPower();
    }

    protected abstract Power createPower();

    public Status usePower(Game game, Player who) {
        System.out.println("Power used");
        System.out.println("Name: " + power.getName());
        System.out.println("Description: " + power.getDescription());
        System.out.println("Cost: " + GameConstants.HERO_POWER_COST);
        return Status.OK;
    }

}
