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
import hotstone.framework.GameBuilder;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.main.Deck;
import hotstone.main.Hand;
import hotstone.main.HeroImpl;
import hotstone.main.Powers;
import hotstone.main.herotypes.Baby;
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
  //If done well, the changes between alpha, beta, etc should be possible just by changing the GameBuilder impl 
  GameBuilder gameBuilder = new AlphaGameBuilder();
  ElixirCollector gameElixircollector = gameBuilder.getGameManaCollector(); 
  Hero findusBaby = gameBuilder.getPlayer1Hero(); 
  Hero pedderBaby = gameBuilder.getPlayer2Hero(); 
  record PlayerInfo(Hero hero, Hand hand, Deck deck) {}; 
  HashMap<Player, PlayerInfo> player_to_info = new HashMap<>();  

  public StandardHotStoneGame() {
    // Construct player_to_info
    player_to_info.put(Player.FINDUS, new PlayerInfo(findusBaby, gameBuilder.getStartHand(), gameBuilder.getStartDeck()));
    player_to_info.put(Player.PEDDERSEN, new PlayerInfo(pedderBaby, gameBuilder.getStartHand(), gameBuilder.getStartDeck()));
    int currentTurn = 0;
    while(getWinner() == null) { 
      //Game Cycle
      Player playerInTurn = getPlayerInTurn();
      Hero heroInTurn = getHero(playerInTurn);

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
    if(currentTurn > 8) { 
         return Player.FINDUS;  
    }
    return null;
  }

  @Override
  public int getTurnNumber() {
    //basic getter
    return currentTurn;
  }

  @Override
  public int getDeckSize(Player who) {

    return 0;
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    return null;
  }

  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return null;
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
  }

  @Override
  public Status playCard(Player who, Card card) {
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
    Powers powerToUse  = Powers.CUTE; 
    return Status.OK;
  }

  @Override
  public void addObserver(GameObserver observer) {
  }
}
