package hotstone.standard.BetaStoneTests;

import hotstone.main.betaImp.BetaElixirCollector;
import hotstone.main.betaImp.BetaWinChecker;
import org.junit.jupiter.api.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestBetaStone {

    private BetaWinChecker winChecker;
    private BetaElixirCollector elixirCollector;

    @BeforeEach
    public void setUp() {
        winChecker = new BetaWinChecker();
        elixirCollector = new BetaElixirCollector();
    }

    @Test
    public void shouldWinWhenPlayer1HealthIsZero() {
        boolean result = winChecker.isWinConditionMet(0, 10);
        assertThat(result, is(true));
    }

    @Test
    public void shouldWinWhenPlayer2HealthIsZero() {
        boolean result = winChecker.isWinConditionMet(10, 0);
        assertThat(result, is(true));
    }

    @Test
    public void shouldNotWinWhenBothPlayersHavePositiveHealth() {
        boolean result = winChecker.isWinConditionMet(10, 10);
        assertThat(result, is(false));
    }

    @Test
    public void shouldSetManaForTurnCorrectly() {
        int mana = elixirCollector.setManaForTurn(1);
        assertThat(mana, is(1));

        mana = elixirCollector.setManaForTurn(2);
        assertThat(mana, is(1));

        mana = elixirCollector.setManaForTurn(3);
        assertThat(mana, is(1));

        mana = elixirCollector.setManaForTurn(4);
        assertThat(mana, is(1));
    }
}