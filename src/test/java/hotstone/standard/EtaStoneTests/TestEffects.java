package hotstone.standard.EtaStoneTests;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.mock;

import hotstone.framework.Card;
import hotstone.framework.Effect;
import hotstone.framework.Player;
import hotstone.main.etaImp.EtaGameBuilder;
import hotstone.standard.CardImpl;
import hotstone.standard.HeroImpl;
import hotstone.standard.StandardHotStoneGame;

public class TestEffects {
    // #region Fields
    private StandardHotStoneGame game;
    private HeroImpl hero1;
    private HeroImpl hero2;

    private CardImpl healMyHurtTheirMinion;
    private CardImpl healMyMinions;
    private CardImpl hurtTheir;
    // #endregion

    // #region Setup
    @BeforeEach
    public void setup() {
        game = mock(StandardHotStoneGame.class);
        List<CardImpl> findusHand = List.of(
                new CardImpl("Minion1", 2, 1, 10, Player.FINDUS),
                new CardImpl("Minion2", 2, 1, 10, Player.FINDUS));
        List<CardImpl> peddersenHand = List.of(
                new CardImpl("Minion3", 2, 1, 10, Player.PEDDERSEN),
                new CardImpl("Minion4", 2, 1, 10, Player.PEDDERSEN));

        Mockito.when(game.getHand(Player.FINDUS)).thenAnswer(invocation -> findusHand);
        Mockito.when(game.getHand(Player.PEDDERSEN)).thenAnswer(invocation -> peddersenHand);

        game = new StandardHotStoneGame(new EtaGameBuilder());

        healMyHurtTheirMinion = new CardImpl("TestCard", 1, 1, 1, Player.FINDUS, effects -> {
            effects.add(new Effect.Builder().forMe().forAll().etaHealthOrKill(+1).build());
            effects.add(new Effect.Builder().forOpponent().forAll().etaHealthOrKill(-1).build());
        });

        healMyMinions = new CardImpl("TestCard", 1, 1, 1, Player.FINDUS, effects -> {
            effects.add(new Effect.Builder().forMe().forAll().etaHealthOrKill(+1).build());
        });

        hurtTheir = new CardImpl("TestCard", 1, 1, 1, Player.FINDUS, effects -> {
            effects.add(new Effect.Builder().forOpponent().forAll().etaHealthOrKill(-1).build());
        });
        // game.addCardToHand(Player.FINDUS, healMeHurtThem);
        // game.addCardToHand(Player.PEDDERSEN, healMeHurtThem);

        hero1 = (HeroImpl) game.getHero(Player.FINDUS);
        hero2 = (HeroImpl) game.getHero(Player.PEDDERSEN);

        // Set mana to 20 to have enough mana to play multiple cards on first turn
        hero1.setMana(20);
        hero2.setMana(20);

    }
    // #endregion

    //#region Helper methods
    public void playAllMinionsInHand(Player who) {
        Iterable<? extends Card> hand = game.getHand(who);
        for (Card card : hand) {
            game.playCard(who, card);
            // Set mana to 20 to have enough mana to play multiple cards on first turn
            hero1.setMana(20);
            hero2.setMana(20);
        }
    }

    public void halfHealthAllMinions(Player who) {
        for (Card card : game.getField(who)) {
            CardImpl cardImpl = (CardImpl) card;
            cardImpl.setHealth(card.getHealth() / 2);
        }
    }

    public List<Integer> getHealths(Player who) {
        List<Integer> healths = new ArrayList<>();
        for (Card card : game.getField(who)) {
            healths.add(card.getHealth());
        }
        return healths;
    }
    //#endregion

    //#region Tests
    @Test
    public void testHealEffectWithAllMinionsPresent() {
        playAllMinionsInHand(Player.FINDUS);
        playAllMinionsInHand(Player.PEDDERSEN);

        halfHealthAllMinions(Player.FINDUS);

        List<Integer> findusMinionsStartingHealth = getHealths(Player.FINDUS);
        System.out.println("Starting healths:");
        findusMinionsStartingHealth.forEach(System.out::println);

        game.addCardToHand(Player.FINDUS, healMyMinions);
        game.playCard(Player.FINDUS, healMyMinions);

        List<Integer> findusMinionsEndingHealth = getHealths(Player.FINDUS);
        System.out.println("Ending healths:");
        findusMinionsEndingHealth.forEach(System.out::println);

        for (int i = 0; i < findusMinionsStartingHealth.size(); i++) {
            int startingHealth = findusMinionsStartingHealth.get(i);
            int endingHealth = findusMinionsEndingHealth.get(i);
            assert (endingHealth == startingHealth + 1);
        }
    }

    @Test
    public void testHurtSelfHero(){
        // TODO: Implement
    }

    @Test
    public void testHealSelfHero(){
        // TODO: Implement
    }

    @Test
    public void testHurtOpponentHero(){
        // TODO: Implement
    }

    @Test
    public void testHealOpponentHero(){
        // TODO: Implement
    }
    //#endregion
}