package hotstone.framework;

import lombok.Getter;
import lombok.NoArgsConstructor;

public class Effect {

    @Getter
    private final EffectTarget playerTarget;
    @Getter
    private final EffectTarget cardTarget;
    @Getter
    private final int etaHealthOrKill;
    @Getter
    private final int etaMana;
    @Getter
    private final int etaDamage;

    protected Effect(Builder builder) {
        this.playerTarget = builder.playerTarget;
        this.cardTarget = builder.cardTarget;
        this.etaHealthOrKill = builder.etaHealthOrKill;
        this.etaMana = builder.etaMana;
        this.etaDamage = builder.etaDamage;
    }

    @NoArgsConstructor
    public static class Builder {
        // Flags to determine who the effect is for
        private EffectTarget playerTarget;

        // Flags to determine if it's for one random card or all cards
        private EffectTarget cardTarget;

        // Flags to determine what the effect is and how it affects the target (health,
        // mana, damage)
        // Can be used to determine if the target is killed or healed, negative or
        // positive values
        private int etaHealthOrKill;
        private int etaMana;
        private int etaDamage;

        public Builder forMe() {
            playerTarget = EffectTarget.SELF;
            return this;
        }

        public Builder forOpponent() {
            playerTarget = EffectTarget.OPPONENT;
            return this;
        }

        public Builder forAll() {
            cardTarget = EffectTarget.ALL;
            return this;
        }

        public Builder forRandom() {
            cardTarget = EffectTarget.RANDOM;
            return this;
        }

        public Builder etaHealthOrKill(int etaHealthOrKill) {
            this.etaHealthOrKill = etaHealthOrKill;
            return this;
        }

        public Builder etaMana(int etaMana) {
            this.etaMana = etaMana;
            return this;
        }

        public Builder etaDamage(int etaDamage) {
            this.etaDamage = etaDamage;
            return this;
        }

        public Effect build() {
            return new Effect(this);
        }

    }

}