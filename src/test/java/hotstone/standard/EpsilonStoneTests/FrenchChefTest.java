package hotstone.standard.EpsilonStoneTests;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.main.herotypes.FrenchChef;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardHotStoneGame;

public class FrenchChefTest {
    private Game game;
    private FrenchChef frenchChef;

    @BeforeEach
    public void setUp() {
        game = new StandardHotStoneGame(new AlphaGameBuilder());
        frenchChef = new FrenchChef(5, 30, true, GameConstants.FRENCH_CHEF_HERO_TYPE, Player.FINDUS);
    }

    @Test
    public void testUsePowerWithNoMinions(){
        Status status = frenchChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.NO_MINIONS_IN_FIELD));
    }

    @Test
    public void testUsePowerOnOpponentMinionThatKills() {
        Card uno = game.getCardInHand(Player.PEDDERSEN, 0);
        game.playCard(Player.PEDDERSEN, uno);

        Status status = frenchChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.OK));
        assertThat(uno.getHealth(), is(0));
    }

    @Test
    public void testUsePowerOnOpponentMinionThatDoesNotKill() {
        Card tres = game.getCardInHand(Player.PEDDERSEN, 2);
        game.playCard(Player.PEDDERSEN, tres);

        Status status = frenchChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.OK));
        assertThat(tres.getHealth(), is(1));
    }
}