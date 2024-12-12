package hotstone.main.etaImp;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Effect;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardDeck;

public class EtaDeck extends StandardDeck {

    public EtaDeck(Player player) {
        cards = new Stack<>();

        List<Card> cardList = Arrays.asList(
                new CardImpl(GameConstants.BROWN_RICE_CARD, 1, 1, 1, player, effects -> {
                    effects.add(new Effect.Builder().forOpponent().forHero().etaHealth(-1).build());
                }),
                new CardImpl(GameConstants.FRENCH_FRIES_CARD, 1, 2, 1, player),
                new CardImpl(GameConstants.GREEN_SALAD_CARD, 2, 2, 3, player),
                new CardImpl(GameConstants.TOMATO_SALAD_CARD, 2, 2, 2, player, effects -> {
                    effects.add(new Effect.Builder().forMe().forRandom().etaAttack(+1).build());
                }),
                new CardImpl(GameConstants.POKE_BOWL_CARD, 3, 2, 3, player, effects -> {
                    effects.add(new Effect.Builder().forMe().forHero().etaHealth(+2).build());
                }),
                new CardImpl(GameConstants.PUMPKIN_SOUP_CARD, 4, 2, 7, player),
                new CardImpl(GameConstants.NOODLE_SOUP_CARD, 4, 5, 3, player, effects -> {
                    // TODO: Implement draw card effect :)
                    effects.add(new Effect.Builder().forMe().drawCard().build());
                }),
                new CardImpl(GameConstants.SPRING_ROLLS_CARD, 5, 3, 7, player),
                new CardImpl(GameConstants.BAKED_SALMON_CARD, 5, 8, 2, player),
                new CardImpl(GameConstants.CHICKEN_CURRY_CARD, 6, 4, 4, player, effects -> {
                    effects.add(new Effect.Builder().forOpponent().forRandom().kill().build());
                }),
                new CardImpl(GameConstants.BEEF_BURGER_CARD, 6, 8, 6, player, effects -> {
                    effects.add(new Effect.Builder().forOpponent().forRandom().etaAttack(+2).build());
                }),
                new CardImpl(GameConstants.FILET_MIGNON_CARD, 7, 9, 5, player));
        shuffledCards = new Card[cardList.size() * 2];
        for (int i = 0; i < cardList.size(); i++) {
            shuffledCards[2 * i] = cardList.get(i);
            shuffledCards[2 * i + 1] = cardList.get(i);
        }

        shuffle();
        topThree();
        populateCards();
    }

}
