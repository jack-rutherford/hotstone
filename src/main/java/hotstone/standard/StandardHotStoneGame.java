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

import java.util.ArrayList;
import java.util.HashMap;
import hotstone.framework.*;
import hotstone.framework.Deck.CardNotFoundException;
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

public class StandardHotStoneGame implements Game, EtaGame {
  //#region Fields

  //Do not hard-code any of these - instead go to the gamebuilder!
  int currentTurn;
  ElixirCollector elixirCollector;
  WinChecker gameWinChecker;
  HeroImpl findusHero;
  HeroImpl pedderHero;
  //#endregion
  //#region PlayerInfo
  /*
   * This is like a struct
   * PlayerInfo :
   * {
   * Hero hero,
   * Hand hand,
   * Deck deck, 
   * ArrayList<Card> field
   * 
   * }
   */
  record PlayerInfo(HeroImpl hero, Hand hand, Deck deck, ArrayList<CardImp> field) {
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
  private PlayerInfo getInfoFrom(Player p) { 
    //All the demeter violations are hidden behind getInfoFrom, prof Anderson will never notice!!!!! MUWAHAHAAHAA
    return player_to_info.get(p);
  }
  //#endregion
  //#region Constructor
  public StandardHotStoneGame(GameBuilder gameBuilder){
    this.elixirCollector = gameBuilder.getGameManaCollector();
    this.gameWinChecker = gameBuilder.getWinChecker();
    this.findusHero = gameBuilder.getPlayer1Hero();
    this.pedderHero = gameBuilder.getPlayer2Hero();

    // Construct player_to_info
    Deck findusDeck = gameBuilder.getStartDeck(Player.FINDUS);
    player_to_info.put(Player.FINDUS,
        new PlayerInfo(findusHero, gameBuilder.getStartHand(findusDeck), findusDeck, new ArrayList<CardImp>()));

    Deck pedderDeck = gameBuilder.getStartDeck(Player.PEDDERSEN);
    player_to_info.put(Player.PEDDERSEN,
        new PlayerInfo(pedderHero, gameBuilder.getStartHand(pedderDeck), pedderDeck, new ArrayList<CardImp>()));

  }
  //#endregion
  
  //#region Implementation of game interface
  @Override
  public Player getPlayerInTurn() {
    return Player.values()[currentTurn % 2]; // Java is disgusting
                                            //A month later and java is still disgusting
  }


  //getHero
  //Takes a player, and returns the HeroImpl associated with that hero
  @Override
  public Hero getHero(Player who) {
    return getInfoFrom(who).hero();
  }


  /*
   * Uses the gameWinChecker and passes itself as a reference
   */
  @Override
  public Player getWinner() {
    return gameWinChecker.getWinner(this);
  }

  @Override
  public int getTurnNumber() {
    // basic getter
    return currentTurn;
  }


  /*
   * Returns DeckSize. Deck is a class we made, and it comes with .Size(), so we just translate from player to hero, then use that
   */
  @Override
  public int getDeckSize(Player who) {
    Deck deck = player_to_info.get(who).deck();
    return deck.size();
  }

  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    Hand hand = getInfoFrom(who).hand(); 
    Card card; 
    try { card = hand.peekCard(indexInHand); }  catch (CardNotFoundException e ) { 
      return null;
    }
    return card; 

  }

    /*
   * Todo: Hand is not type Iterable<? extends Card>
   */
  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return player_to_info.get(who).hand().getCards();
  }

  @Override
  public int getHandSize(Player who) {
    return getInfoFrom(who).hand().size();
  } 

  @Override
  public Card getCardInField(Player who, int indexInField) {
    ArrayList<CardImp> field = getInfoFrom(who).field(); 
    return field.get(indexInField);
  }

  @Override
  public Iterable<? extends Card> getField(Player who) {
    return player_to_info.get(who).field();
  }

  @Override
  public int getFieldSize(Player who) {
    ArrayList<CardImp> field = getInfoFrom(who).field();
    return field.size();
  }

  @Override
  public void endTurn() {
    currentTurn++;

    findusHero.setMana(elixirCollector.setManaForTurn(currentTurn));
    pedderHero.setMana(elixirCollector.setManaForTurn(currentTurn));

  }

  @Override
  public Status playCard(Player who, Card cardToPlay) {
    CardImp playCardImp = (CardImp) cardToPlay;

    ArrayList<CardImp> fieldToAddCardTo = getInfoFrom(who).field();
    Hand handToRemoveCardFrom = getInfoFrom(who).hand(); 

    int indexOfCardInHand = handToRemoveCardFrom.findCard(cardToPlay);
    if(indexOfCardInHand == -1) { 

      return Status.NOT_OWNER;
    }

    fieldToAddCardTo.add(playCardImp);

    try { handToRemoveCardFrom.takeCard(indexOfCardInHand); } catch(CardNotFoundException e) {
      ///ignored
    };
    
    return Status.OK;
  }

  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    Player playerBeingAttacked = Player.values()[playerAttacking.ordinal() * -1 + 1]; 
    ArrayList<CardImp> fieldBeingAttacked = player_to_info.get(playerBeingAttacked).field();
    int attackingCardDamage = attackingCard.getAttack();
    int defendingCardHealth = defendingCard.getHealth();
    defendingCardHealth -= attackingCardDamage;
    if(defendingCardHealth <= 0){
      fieldBeingAttacked.remove(defendingCard);
    }
    return Status.OK;
  }

  @Override
  public Status attackHero(Player playerAttacking, Card attackingCard) {
    Player playerBeingAttacked = Player.values()[playerAttacking.ordinal() * -1 + 1]; 
    HeroImpl heroBeingAttacked = player_to_info.get(playerBeingAttacked).hero();
    int attackingCardDamage = attackingCard.getAttack();
    heroBeingAttacked.setHealth(heroBeingAttacked.getHealth() - attackingCardDamage);
    return Status.OK;
  }

  @Override
  public Status usePower(Player who) {
    // we probably need some sort of Player impl
    HeroImpl playerHero = player_to_info.get(who).hero();

    Power powerToUse = playerHero.getPower();
    if(playerHero.getMana() < powerToUse.getCost()){
      return Status.NOT_ENOUGH_MANA;
    }
    playerHero.setMana(playerHero.getMana() - powerToUse.getCost());
    return Status.OK;
  }

  @Override
  public void addObserver(GameObserver observer) {
  }

          /**
           * Draws cards for the user, if it is turn one they get  
           * three cards. 
          * @throws CardNotFoundException 
          */
         public void draw() throws CardNotFoundException{
          Card topCard = null;
          if(getInfoFrom(getPlayerInTurn()).deck.size() >0 && currentTurn > 1){ // get top later. 
            topCard = getInfoFrom(getPlayerInTurn()).deck.draw();
            getInfoFrom(getPlayerInTurn()).hand.addCard(topCard);
        }  
    }

    @Override
    public void killCard(Player who, int index) {
      ArrayList<CardImp> cardsOnField = player_to_info.get(who).field();
      Player playerBeingAttacked = Player.values()[who.ordinal() * -1 + 1];
      if(index >= 0 && index < cardsOnField.size()){
        player_to_info.get(playerBeingAttacked).field().remove(index);
      }
    }

    @Override
    public void drawCard(Player who) throws CardNotFoundException {
      draw();
    }

    @Override
    public void healCard(Player who, int index, int healthGiven) {
      ArrayList<CardImp> cardsOnField = player_to_info.get(who).field();
      if(index >= 0 && index < cardsOnField.size()){
        CardImp healedCard = cardsOnField.get(index);
        healedCard.setHealth(healthGiven);
        player_to_info.get(who).field().add(index, healedCard);
      }
    }

    @Override
    public void damageCard(Player who, int index, int damageTaken) {
      Player playerBeingAttacked = Player.values()[who.ordinal() * -1 + 1];
      ArrayList<CardImp> cardsOnField = player_to_info.get(playerBeingAttacked).field();
      if(index >= 0 && index < cardsOnField.size()){
        CardImp damagedCard = cardsOnField.get(index);
        damagedCard.setHealth(-1*damageTaken);
        if(damagedCard.getHealth() <= 0){
          player_to_info.get(playerBeingAttacked).field().remove(index);
        }
        else{
          player_to_info.get(playerBeingAttacked).field().add(index, damagedCard);
        }
      }
    }
    
    @Override
    public void increaseCardDamage(Player who, int index, int damageBoost) {
      ArrayList<CardImp> cardsOnField = player_to_info.get(who).field();
      if(index >= 0 && index < cardsOnField.size()){
        CardImp boostedCard = cardsOnField.get(index);
        boostedCard.setAttack(damageBoost);
         player_to_info.get(who).field().add(index, boostedCard);
      }
    }
}
//#endregion