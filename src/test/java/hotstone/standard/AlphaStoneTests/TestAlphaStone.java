/*
 * Copyright (C) 2022. Henrik Bærbak Christensen, Aarhus University.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *
 *  You may obtain a copy of the License at
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 */

package hotstone.standard.AlphaStoneTests;

/**
 * Skeleton class for AlphaStone test cases
 *
 *    This source code is from the book
 *      "Flexible, Reliable Software:
 *        Using Patterns and Agile Development"
 *      2nd Edition
 *    Author:
 *      Henrik Bærbak Christensen
 *      Department of Computer Science
 *      Aarhus University
 */

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.main.alphaImp.AlphaGameBuilder;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardHotStoneGame;

/**
 * Template for your own ongoing TDD process.
 * Fill it out until you have covered all
 * requirements for the alpha stone game.
 */
public class TestAlphaStone {
  private Game game;

  /**
   * Fixture for AlphaStone testing.
   * 
   * @throws Exception
   */
  @BeforeEach
  public void setUp() throws Exception {
    game = new StandardHotStoneGame(new AlphaGameBuilder());
  }

  // The HotStone specs are quite insisting on how
  // the cards, drawn from the deck, are organized
  // in the hand. So when drawing the top three cards
  // from the deck (uno, dos, tres) they have to
  // be organized in the hand as
  // index 0 = tres; index 1 = dos; index 2 = uno
  // That is, a newly drawn card is 'at the top'
  // of the hand - always entered at position 0
  // and pushing the rest of the cards 1 position
  // 'down'
  @Test
  public void shouldHaveUnoDosTresCardsInitially() {
    // Given a game, Findus has 3 cards in hand
    int count = game.getHandSize(Player.FINDUS);
    assertThat(count, is(4)); // 4 because you start with 3 and then immediately draw a card
    // And these are ordered Tres, Dos, Uno in slot 0,1,2

    // Given card 0 in the hand
    Card card = game.getCardInHand(Player.FINDUS, 0);
    assertThat(card.getName(), is(GameConstants.UNO_CARD));
    assertThat(card.getManaCost(), is(1));
    assertThat(card.getHealth(), is(1));
    assertThat(card.getAttack(), is(1));
    card = game.getCardInHand(Player.FINDUS, 1);
    assertThat(card.getName(), is(GameConstants.DOS_CARD));
    assertThat(card.getManaCost(), is(2));
    assertThat(card.getHealth(), is(2));
    assertThat(card.getAttack(), is(2));
    card = game.getCardInHand(Player.FINDUS, 2);
    assertThat(card.getName(), is(GameConstants.TRES_CARD));
    assertThat(card.getManaCost(), is(3));
    assertThat(card.getHealth(), is(3));
    assertThat(card.getAttack(), is(3));
  }

  @Test
  public void shouldChangePlayersInTurns() {
    assertThat(game.getTurnNumber(), is(0));
    assertThat(game.getPlayerInTurn(), is(Player.FINDUS));
    game.endTurn();
    assertThat(game.getTurnNumber(), is(1));
    assertThat(game.getPlayerInTurn(), is(Player.PEDDERSEN));
    game.endTurn();
    assertThat(game.getTurnNumber(), is(2));
    assertThat(game.getPlayerInTurn(), is(Player.FINDUS));
    
  }

  @Test
  public void findusWinsAfter7Turns() { 
    assertNull(game.getWinner());
    for(int i = 0; i<14;i++ ) { 
      assertNull(game.getWinner());
      game.endTurn(); 
    }
    game.endTurn(); 
    assertThat(game.getWinner(), is(Player.FINDUS));
  }

  @Test
  public void cantUsePowerTwiceInOneTurn() {
    assertThat(game.usePower(Player.FINDUS), is(Status.OK));
    assertThat(game.usePower(Player.FINDUS), is(Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND));
  }

}