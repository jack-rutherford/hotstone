
package hotstone.standard;

import hotstone.framework.Player;
import hotstone.main.WinChecker;

import org.junit.jupiter.api.*;

import java.util.Optional;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

// class WinCheckTestGame extends StandardHotStoneGame {

//     private int turn;
//     private Player winner;

//     public WinCheckTestGame(int turn, Player winner) {
//         this.turn = turn;
//         this.winner = winner;
//     }
    
//     @Override
//     public int getTurnNumber() {
//         return turn;
//     }

//     @Override
//     public Player getWinner() {
//         return winner;
//     }
// }
 
public class TestWinChecker {
    private StandardHotStoneGame game;
 
    // @Test
    // public void testFindusWins() {
    //     game = new WinCheckTestGame(8, Player.FINDUS);
    //     Optional<Player> winner = WinChecker.checkWin(game);
    //     assertThat(winner.get(), is(Player.FINDUS));
    // }

    // @Test
    // public void testNoWinner() {
    //     game = new WinCheckTestGame(3, Player.FINDUS );
    //     Optional<Player> winner = WinChecker.checkWin(game);
    //     assertTrue(winner.isEmpty());
    // }

    @Test
    public void winChecker() {
        game = new StandardHotStoneGame();
        Optional<Player> winner = WinChecker.checkWin(game);
        assertThat(winner.get(), is(Player.FINDUS));
    }
}