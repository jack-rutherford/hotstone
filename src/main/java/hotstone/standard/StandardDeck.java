package hotstone.standard;

import java.util.Random;
import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Deck;

public class StandardDeck implements Deck {
    protected Stack<Card> cards;
    protected Card[] shuffledCards;
    final int size = 24;
     //Any subclass can modify their cards, but all decks have cards hence protected

    @Override
    public Card draw() throws CardNotFoundException {
        if (cards.isEmpty()) {
            throw new CardNotFoundException();
        }
        return cards.pop();
    }

    @Override
    public int size() {
        return cards.size();
    }
    
    protected void shuffle(){
        Random random = new Random();
        for(int i =0; i < size; i++ ){
            int randomIndex = random.nextInt(size);
            swap(i,randomIndex);
        }
    }
    
    protected void swap(int i , int j){
        Card tempCard = shuffledCards[i];
        shuffledCards[i] = shuffledCards[j];
        shuffledCards[j] = tempCard;
    }

    protected void topThree(){
        // Adds card with a cost of one to the top.
        for(int i =0; i < size; i++ ){
            Card currCard = shuffledCards[i];
            if(currCard.getManaCost() == 1){
                swap(i, size -1);
                break; 
            }
        }

        // Adds a card with a cost of 2 or less as the second to last card.
        for(int i =0; i < size-1; i++ ){
            Card currCard = shuffledCards[i];
            if(currCard.getManaCost() <= 2){
                swap(i, size -2);
                break; 
            }
        }

        // Adds a card with a cost of 2 or less as the second to last card.
        for(int i =0; i < size-2; i++ ){
            Card currCard = shuffledCards[i];
            if(currCard.getManaCost() <= 4){
                swap(i, size -3);
                break; 
            }
        }
    }

    protected void populateCards(){
        for(int i =0; i < size; i++ ){
            cards.push(shuffledCards[i]);
        }
    }

}
