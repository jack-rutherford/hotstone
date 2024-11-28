package hotstone.framework;

import lombok.NoArgsConstructor;

public class Effect {
    // private final String isbn;
    // private final String title;
    // private final String author;
    // private final Year published;
    // private final String description;

    private Effect(Builder builder) {
        // this.isbn = builder.isbn;
        // this.title = builder.title;
        // this.author = builder.author;
        // this.published = builder.published;
        // this.description = builder.description;
    }

    @NoArgsConstructor
    public static class Builder {
        // Flags to determine who the effect is for
        private boolean forMe;
        private boolean forOpponent;

        // Flags to determine if it's for one random card or all cards
        private boolean forAll;
        private boolean forRandom;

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

        public Effect build() {
            return new Effect(this);
        }

    }

}