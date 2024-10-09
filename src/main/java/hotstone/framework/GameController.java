package hotstone.framework;

import hotstone.observer.GameObserver;

public class GameController implements Game{
    public int currentTurn; 



    public GameController() {
        /*
         * Initialize Game
         */
        currentTurn = 1; 



        /*
         * Game Loop
         */
        System.out.println("Game");
    }



    @Override
    public void addObserver(GameObserver observer) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addObserver'");
    }



    @Override
    public Player getPlayerInTurn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerInTurn'");
    }



    @Override
    public Hero getHero(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getHero'");
    }



    @Override
    public Player getWinner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWinner'");
    }



    @Override
    public int getTurnNumber() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTurnNumber'");
    }



    @Override
    public int getDeckSize(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDeckSize'");
    }



    @Override
    public Card getCardInHand(Player who, int indexInHand) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCardInHand'");
    }



    @Override
    public Iterable<? extends Card> getHand(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getHand'");
    }



    @Override
    public int getHandSize(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getHandSize'");
    }



    @Override
    public Card getCardInField(Player who, int indexInField) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCardInField'");
    }



    @Override
    public Iterable<? extends Card> getField(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getField'");
    }



    @Override
    public int getFieldSize(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getFieldSize'");
    }



    @Override
    public void endTurn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'endTurn'");
    }



    @Override
    public Status playCard(Player who, Card card) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'playCard'");
    }



    @Override
    public Status attackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attackCard'");
    }



    @Override
    public Status attackHero(Player playerAttacking, Card attackingCard) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attackHero'");
    }



    @Override
    public Status usePower(Player who) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'usePower'");
    }
    

}
