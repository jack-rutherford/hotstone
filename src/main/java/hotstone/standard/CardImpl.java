package hotstone.standard;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import hotstone.framework.Card;
import hotstone.framework.Effect;
import hotstone.framework.EffectUtils.EffectType;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Utility;
import lombok.Getter;
import lombok.Setter;

/**
 * Constructs the defintion of what a card should be.
 * 
 */
public class CardImpl implements Card {
    // #region Fields, Getters, and Setters
    @Getter
    private final String name;
    @Getter
    @Setter
    private int manaCost;
    @Getter
    @Setter
    private int attack;
    @Getter
    private int health;
    @Getter
    private boolean isActive;
    @Getter
    private boolean isAlive;
    @Getter
    private final boolean isPowerCard;
    @Getter
    private final Player owner; // Change from final if cards can be stolen (change owners) in future version
    @Getter
    private final List<Effect> effects;

    private final int MAX_HEALTH;
    // #endregion

    // #region Constructors
    public CardImpl(String name, int manaCost, int attack, int health, Player owner) {
        this.name = name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health;
        this.owner = owner;
        this.isPowerCard = false;
        isActive = false;
        isAlive = true;
        MAX_HEALTH = health;
        effects = new ArrayList<>();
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
        effects = new ArrayList<>();
    }

    public CardImpl(String name, int manaCost, int attack, int health, Player owner,
            Consumer<List<Effect>> effectBuilder) {
        this.name = name;
        this.manaCost = manaCost;
        this.attack = attack;
        this.health = health;
        this.owner = owner;
        this.isPowerCard = false;
        isActive = false;
        isAlive = true;
        MAX_HEALTH = health;
        this.effects = new ArrayList<>();
        effectBuilder.accept(effects);
    }
    // #endregion

    // #region Helper Methods
    private List<Card> getField(Game game, Player player) {
        ArrayList<Card> field = new ArrayList<>();
        game.getField(player).forEach(field::add);
        return field;
    }

    private Hero getHero(Game game, Player player) {
        return game.getHero(player);
    }

    private Card selectRandomCard(List<Card> cards) {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.get((int) (Math.random() * cards.size()));
    }

    private void applyTargetedEffect(Effect effect, List<Card> field, Hero targetHero) {

        // This is a lambda function that applies the effect to the card, and takes two
        // inputs (card and effect)
        BiConsumer<CardImpl, Effect> applyEffectCard = (card, eff) -> {
            if (eff.getEffectType() == EffectType.KILL) {
                card.setHealth(0);
            } else {
                card.setHealth(card.getHealth() + eff.getEtaHealthOrKill());
            }
            card.setManaCost(card.getManaCost() + eff.getEtaMana());
            card.setAttack(card.getAttack() + eff.getEtaDamage());
        };

        BiConsumer<HeroImpl, Effect> applyEffectHero = (hero, eff) -> {
            if (eff.getEffectType() == EffectType.KILL) {
                hero.setHealth(0);
            } else {
                hero.setHealth(hero.getHealth() + eff.getEtaHealthOrKill());
            }
            hero.setMana(hero.getMana() + eff.getEtaMana());
        };

        // Apply the effect to the target card
        switch (effect.getCardTarget()) {
            case ALL -> {
                for (Card card : field) {
                    applyEffectCard.accept((CardImpl) card, effect);
                }
            }
            case RANDOM -> {
                Card randomCard = selectRandomCard(field);
                if (randomCard != null) {
                    applyEffectCard.accept((CardImpl) randomCard, effect);
                }
            }
            case HERO -> {
                applyEffectHero.accept((HeroImpl) targetHero, effect);
            }
        }
    }

    // #endregion

    // #region Methods
    /**
     * Sets the activity of the card.
     * 
     * @isActive is set to true or false.
     */
    public void setIsActive(boolean activity) {
        isActive = activity == true;
    }

    /**
     * Applies an effect to this card or other cards based on the effect's target.
     */
    public void applyEffect(Effect effect, Card targetCard, Game game) {
        // Get the cards on the field of the player who owns the target card
        List<Card> selfCards = getField(game, owner);
        Hero selfHero = getHero(game, owner);

        // Get the cards on the field of the opponent
        Player opponent = Utility.computeOpponent(owner);
        List<Card> opponentCards = getField(game, opponent);
        Hero opponentHero = getHero(game, opponent);

        switch (effect.getPlayerTarget()) {
            case SELF -> {
                if (this.owner.equals(targetCard.getOwner())) {
                    applyTargetedEffect(effect, selfCards, selfHero);
                }
            }
            case OPPONENT -> {
                if (!this.owner.equals(targetCard.getOwner())) {
                    applyTargetedEffect(effect, opponentCards, opponentHero);
                }
            }
        }
    }

    /**
     * Changes the health of the card.
     * 
     * @health is modify to take damage or get healed.
     */
    public void setHealth(int healthChange) {
        // Make it so that health can't go above MAX_HEALTH
        health = Math.min(MAX_HEALTH, healthChange);

        if (health <= 0) {
            isAlive = false;
            isActive = false;
            health = 0;
        }
    }

    // #region Overrides
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (obj instanceof CardImpl card) {
            return card.getName().equals(name)
                    && (owner != null ? owner.equals(card.getOwner()) : card.getOwner() == null)
                    && card.getHealth() == health
                    && card.getAttack() == attack
                    && card.getManaCost() == manaCost
                    && card.isPowerCard() == isPowerCard
                    && card.getEffects().equals(effects);
        }

        return false;
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + owner.hashCode()
                + health + attack + manaCost + (isPowerCard ? 1 : 0) + effects.hashCode();
        return result;
    }
    // #endregion

}