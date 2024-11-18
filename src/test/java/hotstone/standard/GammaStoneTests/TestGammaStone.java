
package hotstone.standard.GammaStoneTests;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Game;
import hotstone.framework.GameBuilder;
import hotstone.main.gammaImp.GammaGameBuilder;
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
      
   }

 
  }