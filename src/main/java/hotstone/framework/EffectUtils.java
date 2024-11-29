package hotstone.framework;

public class EffectUtils {
    public enum EffectTargetPlayer {
        SELF,
        OPPONENT,
    }

    public enum EffectTargetCard {
        ALL,
        RANDOM,
        SPECIFIC
    }

    public enum EffectType {
        HEAL,
        DAMAGE,
        BUFF,
        DEBUFF,
        MANA_BOOST
    }
}