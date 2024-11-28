package hotstone.framework;

import lombok.Getter;
import lombok.NoArgsConstructor;

public class Effect {
    @Getter
    private final boolean forMe;
    @Getter
    private final boolean forOpponent;
    @Getter
    private final boolean forAll;
    @Getter
    private final boolean forRandom;
    @Getter
    private final int etaHealthOrKill;
    @Getter
    private final int etaMana;
    @Getter
    private final int etaDamage;

    private Effect(Builder builder) {
        this.forMe = builder.forMe;
        this.forOpponent = builder.forOpponent;
        this.forAll = builder.forAll;
        this.forRandom = builder.forRandom;
        this.etaHealthOrKill = builder.etaHealthOrKill;
        this.etaMana = builder.etaMana;
        this.etaDamage = builder.etaDamage;
    }

    @NoArgsConstructor
    public static class Builder {
        // Flags to determine who the effect is for
        private boolean forMe;
        private boolean forOpponent;

        // Flags to determine if it's for one random card or all cards
        private boolean forAll;
        private boolean forRandom;

        // Flags to determine what the effect is and how it affects the target (health,
        // mana, damage)
        // Can be used to determine if the target is killed or healed, negative or
        // positive values
        private int etaHealthOrKill;
        private int etaMana;
        private int etaDamage;

        public Builder forMe() {
            forMe = true;
            return this;
        }

        public Builder forAll() {
            forMe = false;
            return this;
        }

        public Builder forOpponent() {
            forOpponent = true;
            return this;
        }

        public Builder forRandom() {
            forRandom = true;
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