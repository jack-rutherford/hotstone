
package hotstone.standard.GammaStoneTests;
import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.main.gammaImp.GammaGameBuilder;
import hotstone.standard.StandardHotStoneGame;

 import org.junit.jupiter.api.*;
 
 import java.util.ArrayList;
 import java.util.List;
 
 import static org.hamcrest.CoreMatchers.*;
 import static org.hamcrest.MatcherAssert.assertThat;
 
 import hotstone.framework.Game;
 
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
 

 
  }