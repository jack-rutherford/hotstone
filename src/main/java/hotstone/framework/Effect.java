package hotstone.framework;

import hotstone.framework.EffectUtils.EffectTargetCard;
import hotstone.framework.EffectUtils.EffectTargetPlayer;
import hotstone.framework.EffectUtils.EffectType;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class Effect {

    @Getter
    private final EffectTargetPlayer playerTarget;
    @Getter
    private final EffectTargetCard cardTarget;
    @Getter
    private final EffectType effectType;
    @Getter
    private final int etaHealth;
    @Getter
    private final int etaMana;
    @Getter
    private final int etaAttack;

    protected Effect(Builder builder) {
        this.playerTarget = builder.playerTarget;
        this.cardTarget = builder.cardTarget;
        this.etaHealth = builder.etaHealth;
        this.etaMana = builder.etaMana;
        this.etaAttack = builder.etaAttack;
        this.effectType = builder.effectType;
    }

    @NoArgsConstructor
    public static class Builder {
        // Flags to determine who the effect is for
        private EffectTargetPlayer playerTarget;

        // Flags to determine if it's for one random card or all cards
        private EffectTargetCard cardTarget;

        // Flags to determine what the effect is (heal, damage, buff, debuff, mana
        // boost,
        // mana drain, kill) Only kill is implemented, TODO: add more later
        private EffectType effectType;

        // Flags to determine what the effect is and how it affects the target (health,
        // mana, damage)
        // Can be used to determine if the target is killed or healed, negative or
        // positive values
        private int etaHealth;
        private int etaMana;
        private int etaAttack;

        public Builder forMe() {
            this.playerTarget = EffectTargetPlayer.SELF;
            return this;
        }

        public Builder forOpponent() {
            this.playerTarget = EffectTargetPlayer.OPPONENT;
            return this;
        }

        public Builder forAll() {
            this.cardTarget = EffectTargetCard.ALL;
            return this;
        }

        public Builder forRandom() {
            this.cardTarget = EffectTargetCard.RANDOM;
            return this;
        }

        public Builder forHero() {
            this.cardTarget = EffectTargetCard.HERO;
            return this;
        }

        public Builder drawCard() {
            this.cardTarget = EffectTargetCard.DRAW;
            return this;
        }

        public Builder etaHealth(int etaHealth) {
            this.etaHealth = etaHealth;
            return this;
        }

        public Builder etaMana(int etaMana) {
            this.etaMana = etaMana;
            return this;
        }

        public Builder etaAttack(int etaAttack) {
            this.etaAttack = etaAttack;
            return this;
        }

        public Builder kill() {
            this.effectType = EffectType.KILL;
            return this;
        }

        public Effect build() {
            return new Effect(this);
        }

    }

}