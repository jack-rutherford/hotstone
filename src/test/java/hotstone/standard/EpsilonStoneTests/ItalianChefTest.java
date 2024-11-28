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
import hotstone.main.herotypes.ItalianChef;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardHotStoneGame;


public class ItalianChefTest {

    private Game game;
    private ItalianChef italianChef;

    @BeforeEach
    public void setUp() {
        game = new StandardHotStoneGame(new AlphaGameBuilder());
        italianChef = new ItalianChef(5, 30, true, GameConstants.ITALIAN_CHEF_HERO_TYPE, Player.FINDUS);
    }

    @Test
    public void testUsePowerWithNoMinions(){
        Status status = italianChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.NO_MINIONS_IN_FIELD));
    }

    @Test
    public void testUsePowerOwnMinionUno() {
        Card uno = game.getCardInHand(Player.FINDUS, 0);
        game.playCard(Player.FINDUS, uno);

        Status status = italianChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.OK));
        assertThat(uno.getAttack(), is(3));
    }

    @Test
    public void testUsePowerOwnMinionTres() {
        Card tres = game.getCardInHand(Player.FINDUS, 2);
        game.playCard(Player.FINDUS, tres);

        Status status = italianChef.usePower(game, Player.FINDUS);
        assertThat(status, is(Status.OK));
        assertThat(tres.getAttack(), is(5));
    }
}