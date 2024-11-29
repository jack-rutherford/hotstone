package hotstone.framework;

public enum EffectTarget {
    SELF,           // Targets the card's owner
    OPPONENT,       // Targets the opponent's cards
    ALL,            // Targets all cards
    RANDOM,         // Targets a random card
    SPECIFIC        // Targets a specific card (may require additional logic)
}