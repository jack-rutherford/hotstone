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

 /*
  * 

  */


package hotstone.standard;

import java.util.HashMap;

import hotstone.framework.Card;
import hotstone.framework.ElixirCollector;
import hotstone.framework.Game;
import hotstone.framework.GameBuilder;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.WinChecker;
import hotstone.main.Deck;
import hotstone.main.Hand;
import hotstone.main.HeroImpl;
import hotstone.main.Powers;
import hotstone.observer.GameObserver;

/** This is the 'temporary test stub' in TDD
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
  
  /*
   * This can be the only line of code that needs to change between game versions. 
   * AlphaGameBuilder provides all the implementations of interfaces for AlphaStone
   */
  GameBuilder gameBuilder = new AlphaGameBuilder();


  /*
   * Use GameBuilder to get all the correct impls for whichever version we chose
   */
  ElixirCollector gameElixircollector = gameBuilder.getGameManaCollector(); 
  WinChecker gameWinChecker = gameBuilder.getWinChecker();
  HeroImpl findusHero = gameBuilder.getPlayer1Hero(); 
  HeroImpl pedderHero = gameBuilder.getPlayer2Hero(); 

  /*
   * This is like a struct
   * PlayerInfo : 
   * { 
   *    Hero hero,
   *    Hand hand, 
   *    Deck deck
   * 
   * }
   */
  record PlayerInfo(HeroImpl hero, Hand hand, Deck deck) {}; 
  //Player to info 
  /*
   * {
   *  Findus : {findus's info struct}
   * Peddersen : {peddersen's info struct}
   * }
   * 
   */
  HashMap<Player, PlayerInfo> player_to_info = new HashMap<>();  

  public StandardHotStoneGame() {
    // Construct player_to_info
    player_to_info.put(Player.FINDUS, new PlayerInfo(findusHero, gameBuilder.getStartHand(), gameBuilder.getStartDeck()));
    player_to_info.put(Player.PEDDERSEN, new PlayerInfo(pedderHero, gameBuilder.getStartHand(), gameBuilder.getStartDeck()));
    int currentTurn = 0;

    //Per Round, there are 2 "turns"
    while(getWinner() == null) { 
      //Game Cycle

      //First player goes
      Player playerInTurn = getPlayerInTurn();
      HeroImpl heroInTurn = (HeroImpl) getHero(playerInTurn);
      currentTurn++; 
      //Second player goes

      //Round ends, mana resets
      endTurn();
    }

}


  @Override
  public Player getPlayerInTurn() {
    return Player.values()[currentTurn % 2]; //Java is disgusting 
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
    //basic getter
    return currentTurn;
  }

  @Override
  public int getDeckSize(Player who) {
    Deck deck = player_to_info.get(who).deck();
    return deck.getSize();
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    return null;
  }

  @Override
  /*
   * Todo: Hand is not type Iterable<? extends Card>
   */
  public Iterable<? extends Card> getHand(Player who) {
    return player_to_info.get(who).hand();
  }

  @Override
  public int getHandSize(Player who) {
    return 3;
  } // FAKE-IT

  @Override
  public Card getCardInField(Player who, int indexInField) {
    return null;
  }

  @Override
  public Iterable<? extends Card> getField(Player who) {
    return null;
  }

  @Override
  public int getFieldSize(Player who) {
    return 0;
  }

  @Override
  public void endTurn() {
    currentTurn++; 

    findusHero.setMana(gameElixircollector.setManaForTurn(currentTurn));
    pedderHero.setMana(gameElixircollector.setManaForTurn(currentTurn));


  }

  @Override
  public Status playCard(Player who, Card card) {

    //Moves a card from a player's hand to their field
    
    return null;
  }

  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    return null;
  }

  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    return null;
  }

  @Override
  public Status usePower(Player who) {
    //we probably need some sort of Player impl
    HeroImpl playerHero = player_to_info.get(who).hero(); 

    Powers powerToUse  = playerHero.getPower(); 
    return Status.OK;
  }

  @Override
  public void addObserver(GameObserver observer) {
  }
}
