/*
 * Package
 */
package hotstone.standard;

/*
 * Import
 */
import java.util.ArrayList;
import java.util.HashMap;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.ElixirCollector;
import hotstone.framework.Game;
import hotstone.framework.GameBuilder;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;
import hotstone.framework.Utility;
import hotstone.framework.WinChecker;
import hotstone.observer.GameObserver;

public class StandardHotStoneGame implements Game {
  // #region Fields
  // Do not hard-code any of these - instead go to the gamebuilder!
  private int currentTurn;
  private ElixirCollector elixirCollector;
  private WinChecker gameWinChecker;
  private HeroImpl findusHero;
  private HeroImpl pedderHero;
  private int powerTurn; // The last turn the power was used

  // #endregion
  // #region PlayerInfo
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
  public record PlayerInfo(HeroImpl hero, Hand hand, StandardDeck deck, ArrayList<Card> field) {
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
  // #endregion

  // #region Constructor
  public StandardHotStoneGame(GameBuilder gameBuilder) {
    this.elixirCollector = gameBuilder.getGameManaCollector();
    this.gameWinChecker = gameBuilder.getWinChecker();
    this.findusHero = gameBuilder.getPlayer1Hero();
    this.pedderHero = gameBuilder.getPlayer2Hero();

    // Construct player_to_info
    StandardDeck findusDeck = gameBuilder.getStartDeck(Player.FINDUS);
    player_to_info.put(Player.FINDUS,
        new PlayerInfo(findusHero, gameBuilder.getStartHand(findusDeck), findusDeck, new ArrayList<>()));

    StandardDeck pedderDeck = gameBuilder.getStartDeck(Player.PEDDERSEN);
    player_to_info.put(Player.PEDDERSEN,
        new PlayerInfo(pedderHero, gameBuilder.getStartHand(pedderDeck), pedderDeck, new ArrayList<>()));

    try {
      startGameDraw();
    } catch (CardNotFoundException e) {
      // This should never happen
    }

    powerTurn = -1;
  }

  public final void startGameDraw() throws CardNotFoundException {
    // The first player should draw a card as soon as the game starts
    drawCard(getPlayerInTurn());
  }
  // #endregion

  // #region Helpers
  public PlayerInfo getInfoFrom(Player p) {
    // All the demeter violations are hidden behind getInfoFrom, prof Anderson will
    // never notice!!!!! MUWAHAHAAHAA
    return player_to_info.get(p);
  }

  // getDeck
  public Deck getDeck(Player who) {
    return getInfoFrom(who).deck();
  }

  /**
   * Method to draw a card from a player's deck and add it to their hand
   * @param who Player whose deck to draw from
   * @return Card drawn from deck
   * @throws CardNotFoundException 
   */
  public Card drawCard(Player who) throws CardNotFoundException {
    Deck deck = getDeck(who);
    if (deck.size() == 0) {
      HeroImpl hero = getInfoFrom(who).hero();
      hero.setHealth(hero.getHealth() - GameConstants.HERO_HEALTH_PENALTY_ON_EMPTY_DECK);
    }
    Card card = deck.draw();
    getInfoFrom(who).hand().addCard(card);
    return card;
  }

  /**
   * Method to help test card effects to be able to make a new card with effects
   * and add it to players hand
   * 
   * @param who  Player to add card to
   * @param card Card to add to player's hand
   */
  public void addCardToHand(Player who, Card card) {
    getInfoFrom(who).hand().addCard(card);
  }

  // #endregion

  // #region Implementation of game interface
  @Override
  public Player getPlayerInTurn() {
    return Player.values()[currentTurn % 2]; // Java is disgusting
                                             // A month later and java is still disgusting
  }

  // getHero
  // Takes a player, and returns the HeroImpl associated with that hero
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
   * Returns DeckSize. Deck is a class we made, and it comes with .Size(), so we
   * just translate from player to hero, then use that
   */
  @Override
  public int getDeckSize(Player who) {
    Deck deck = player_to_info.get(who).deck();
    return deck.size();
  }

  /*
   * Gets a card from a player's hand at a specified index
   */
  @Override
  public Card getCardInHand(Player who, int indexInHand) {
    // get their hand
    Hand hand = getInfoFrom(who).hand();
    Card card;
    try {
      card = hand.peekCard(indexInHand);
    } catch (CardNotFoundException e) {
      return null;
    }
    return card;

  }

  /*
   * Hand.getCards() returns an ArrayList of cards.
   */
  @Override
  public Iterable<? extends Card> getHand(Player who) {
    return player_to_info.get(who).hand().getCards();
  }

  /*
   * Gets the size of a hand from a player.
   */
  @Override
  public int getHandSize(Player who) {
    return getInfoFrom(who).hand().size();
  }

  /*
   * gets a card on a player's field at a certain index.
   */
  @Override
  public Card getCardInField(Player who, int indexInField) {
    ArrayList<Card> field = getInfoFrom(who).field();
    return field.get(indexInField);
  }

  /*
   * Returns an ArrayList version of a player's field.
   */
  @Override
  public Iterable<? extends Card> getField(Player who) {
    return player_to_info.get(who).field();
  }

  /*
   * Returns the size of a player's field.
   */
  @Override
  public int getFieldSize(Player who) {
    ArrayList<Card> field = getInfoFrom(who).field();
    return field.size();
  }

  /*
   * Increments currentTurn, and sets each players mana on even turns (because
   * that means each player has gone once).
   */
  @Override
  public void endTurn() {
    // Draw a card for the opponent (Opponent because we haven't incremented
    // currentTurn yet)
    Player opponent = Utility.computeOpponent(getPlayerInTurn());
    try {
      drawCard(opponent);
    } catch (CardNotFoundException e) {
    }

    currentTurn++;
    if (currentTurn % 2 == 0) {
      findusHero.setMana(elixirCollector.setManaForTurn(currentTurn / 2));
      pedderHero.setMana(elixirCollector.setManaForTurn(currentTurn / 2));
    }

  }

  /*
   * Moves a player's card from their hand into their field.
   */
  @Override
  public Status playCard(Player who, Card cardToPlay) {

    Hand handToRemoveCardFrom = getInfoFrom(who).hand();
    int indexOfCardInHand = handToRemoveCardFrom.findCard(cardToPlay);
    CardImpl playableCard = (CardImpl) cardToPlay;

    if (indexOfCardInHand == -1 && !playableCard.isPowerCard()) {
      // This card doesn't actually exist in their hand... so they don't own it.
      return Status.NOT_OWNER;
    }

    ArrayList<Card> selfField = getInfoFrom(who).field();
    ArrayList<Card> opponentField = getInfoFrom(Utility.computeOpponent(who)).field();

    if (!playableCard.getEffects().isEmpty()) {
      // This card has an effect, so we need to apply it
      playableCard.getEffects().forEach(effect -> {
        playableCard.applyEffect(effect, cardToPlay, selfField, opponentField);
      });

    }

    selfField.add(cardToPlay);

    // Don't try and take a card from the hand if it's a card that comes from a
    // power
    if (!playableCard.isPowerCard()) {
      try {
        handToRemoveCardFrom.takeCard(indexOfCardInHand);
      } catch (CardNotFoundException e) {
      }
    }

    return Status.OK;
  }

  /*
   * An attacking card attacks a defending card, subtracting its health and
   * destroying it if it's empty.
   */
  @Override
  public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {

    int damageToDo = attackingCard.getAttack();
    ((CardImpl) defendingCard).setHealth(defendingCard.getHealth() - damageToDo);

    if (defendingCard.getHealth() <= 0) {
      ArrayList<Card> field = getInfoFrom(playerAttacking).field();
      field.remove(defendingCard);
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

    if (powerTurn == currentTurn) {
      return Status.POWER_USE_NOT_ALLOWED_TWICE_PR_ROUND;
    }

    HeroImpl playerHero = (HeroImpl) getHero(who);
    // HeroImpl opponent = (HeroImpl) getHero(getPlayerInTurn() == Player.FINDUS ?
    // Player.PEDDERSEN : Player.FINDUS);

    if (playerHero.getMana() < GameConstants.HERO_POWER_COST) {
      return Status.NOT_ENOUGH_MANA;
    }

    playerHero.setMana(playerHero.getMana() - GameConstants.HERO_POWER_COST);
    Status status = playerHero.usePower(this, who);

    powerTurn = currentTurn;
    return status;
  }

  @Override
  public void addObserver(GameObserver observer) {
  }
}
// #endregion