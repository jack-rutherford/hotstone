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
 */

package hotstone.standard;

import java.util.HashMap;
import hotstone.framework.*;
import hotstone.main.*;
import hotstone.main.Deck.CardNotFoundException;
import hotstone.observer.GameObserver;

/**
 * This is the 'temporary test stub' in TDD
 * terms: the initial empty but compilable implementation
 * of the game interface.
 *
 * It already includes a bit of FAKE-IT code for the first
 * test case about hand management.
 *
 * Start solving the AlphaStone exercise by
 * following the TDD rythm: pick a one-step-test
 * from your test list, quickly add a test,
 * run it to see it fail, and then modify this
 * implementing class (and supporting classes)
 * to make your test case run. Refactor and repeat.
 *
 * While this is the implementation of Game for
 * the AlphaStone game, you will constantly
 * refactor it over the course of the exercises
 * to become the 'core implementation' which will
 * enable a lot of game variants. This is also
 * why it is not called 'AlphaGame'.
 */

public class StandardHotStoneGame implements Game {

  int currentTurn;

  ElixirCollector elixirCollector;
  WinChecker gameWinChecker;

  /*
   * This is like a struct
   * PlayerInfo :
   * {
   * Hero hero,
   * Hand hand,
   * Deck deck
   * 
   * }
   */
  record PlayerInfo(HeroImpl hero, Hand hand, Deck deck) {
  };

  // Player to info
  /*
   * {
   * Findus : {findus's info struct}
   * Peddersen : {peddersen's info struct}
   * }
   * 
   */
  HashMap<Player, PlayerInfo> player_to_info = new HashMap<>();

  HeroImpl findusHero;
  HeroImpl pedderHero;

  public StandardHotStoneGame(GameBuilder gameBuilder) throws CardNotFoundException {
    this.elixirCollector = gameBuilder.getGameManaCollector();
    this.gameWinChecker = gameBuilder.getWinChecker();
    this.findusHero = gameBuilder.getPlayer1Hero();
    this.pedderHero = gameBuilder.getPlayer2Hero();

    // Construct player_to_info
    Deck findusDeck = gameBuilder.getStartDeck(Player.FINDUS);
    player_to_info.put(Player.FINDUS,
        new PlayerInfo(findusHero, gameBuilder.getStartHand(findusDeck), findusDeck));

    Deck pedderDeck = gameBuilder.getStartDeck(Player.PEDDERSEN);
    player_to_info.put(Player.PEDDERSEN,
        new PlayerInfo(pedderHero, gameBuilder.getStartHand(pedderDeck), pedderDeck));

  }

  @Override
  public Player getPlayerInTurn() {
    return Player.values()[currentTurn % 2]; // Java is disgusting
  }

  @Override
  public Hero getHero(Player who) {
    return player_to_info.get(who).hero();
  }

  @Override
  public Player getWinner() {
    return gameWinChecker.getWinner(this);
  }

  @Override
  public int getTurnNumber() {
    // basic getter
    return currentTurn;
  }

  @Override
  public int getDeckSize(Player who) {

    // TODO: fill in as part of alpha
    return 0;
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    // TODO: fill in as part of alpha
    return null;
  }

  @Override
  /*
   * Todo: Hand is not type Iterable<? extends Card>
   */
  public Iterable<? extends Card> getHand(Player who) {
    return player_to_info.get(who).hand().getCards();
  }

  @Override
  public int getHandSize(Player who) {
    // TODO: fill in as part of alpha
    return 3;
  } // FAKE-IT

  @Override
  public Card getCardInField(Player who, int indexInField) {
    // TODO: fill in as part of alpha
    return null;
  }

  @Override
  public Iterable<? extends Card> getField(Player who) {
    // TODO: fill in as part of alpha
    return null;
  }

  @Override
  public int getFieldSize(Player who) {
    // TODO: fill in as part of alpha
    return 0;
  }

  @Override
  public void endTurn() {
    currentTurn++;

    findusHero.setMana(elixirCollector.setManaForTurn(currentTurn));
    pedderHero.setMana(elixirCollector.setManaForTurn(currentTurn));

  }

  @Override
  public Status playCard(Player who, Card card) {

    // TODO: fill in as part of alpha
    // Moves a card from a player's hand to their field

    return null;
  }

  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    // TODO: fill in as part of alpha
    return null;
  }

  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    // TODO: fill in as part of alpha
    return null;
  }

  @Override
  public Status usePower(Player who) {
    // we probably need some sort of Player impl
    HeroImpl playerHero = player_to_info.get(who).hero();

    // this will get more interesting in GammaStone
    Power powerToUse = playerHero.getPower();

    // doesn't this need to use the mana and mark the hero as no longer active?
    return Status.OK;
  }

  @Override
  public void addObserver(GameObserver observer) {
  }
}
