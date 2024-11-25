package hotstone.standard;

import java.util.ArrayList;

import hotstone.framework.Card;

public class StandardDrawHandler {
  public record PlayerInfo(HeroImpl hero, Hand hand, StandardDeck deck, ArrayList<Card> field) {
  };
}
