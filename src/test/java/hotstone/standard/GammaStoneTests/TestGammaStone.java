
package hotstone.standard.GammaStoneTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import hotstone.framework.Game;
import hotstone.framework.GameBuilder;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.main.gammaImp.GammaGameBuilder;
import hotstone.standard.HeroImpl;
import hotstone.standard.StandardHotStoneGame;
 
 /**
  * Template for your own ongoing TDD process.
  * Fill it out until you have covered all
  * requirements for the alpha stone game.
  */
 public class TestGammaStone {
   private Game game;
 
   /**
    * Fixture for AlphaStone testing.
    * 
    * @throws Exception
    */
   @BeforeEach
   public void setUp() throws Exception {
      GameBuilder gammaGameBuilder = new GammaGameBuilder();
      game = new StandardHotStoneGame(gammaGameBuilder);
   }
 
   @Test
   public void testThaiChef() {
      Player player = game.getPlayerInTurn();
      Hero hero = game.getHero(player);
      Hero opponent = game.getHero(player == Player.FINDUS ? Player.PEDDERSEN : Player.FINDUS);

      // Check if the hero has the correct health
      assertThat(hero.getHealth(), is(10));

      // Check if the hero has the correct mana
      assertThat(hero.getMana(), is(3));
   }

   @Test void testThaiChefPower(){
      Player player = game.getPlayerInTurn();
      Hero hero = game.getHero(player);
      Hero opponent = game.getHero(player == Player.FINDUS ? Player.PEDDERSEN : Player.FINDUS);

      // Check if the hero has the correct health
      assertThat(hero.getHealth(), is(10));

      // Check if the hero has the correct mana
      assertThat(hero.getMana(), is(3));

      HeroImpl thaiChef = (HeroImpl) hero; // Cast hero to ThaiChef

      // Check if the hero has the correct power
      assertThat(game.usePower(player), is(Status.OK));
      assertThat(thaiChef.getPower().getDescription(), is("Opp H: (0,-2) to say “opponent hero suffer (0,-2) on (mana, health)”"));
      assertThat(thaiChef.getPower().getCost(), is(2));

      // Check if the power is used correctly
      assertThat(opponent.getHealth(), is(8));
   }

 
  }