package hotstone.main.etaImp;

import java.util.Random;
import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Deck;
import hotstone.framework.Deck.CardNotFoundException;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;

public class EtaDeck implements Deck{
    Stack<Card> cards; 
Card[] shuffledCards;
    final int size = 24;
    public EtaDeck(Player player){
        cards = new Stack<>();
        
        Card brownRice = new CardImpl("BrownRice",1,1,2, player);
        Card frenchFries= new CardImpl("FrenchFries",1, 2, 1, player);
        Card greenSalad = new CardImpl("GreenSalad",2,2,3,player);
        Card tomatoSalad = new CardImpl("TomatoSalad",2,3,2,player);
        Card pokeBowl = new CardImpl("PokeBowl",3,2,4,player);
        Card pumpkinSoup = new CardImpl("PumpkinSoup", 4, 2, 7, player);
        Card noodle = new CardImpl("NoodleSoup",4,5,3,player);
        Card springRolls = new CardImpl("SpringRolls", 5, 3, 7, player);
        Card bakedSalmon = new CardImpl("BakedSalmon",5,8,2,player);
        Card chickenCurry = new CardImpl("ChickenCurry", 6, 8, 4, player);
        Card beefBurger = new CardImpl("BeefBurger", 6, 5, 6,player);
        Card filetMignon = new CardImpl("FiletMignon",7,9,5,player);
        
        shuffledCards = new Card[] {brownRice,brownRice,frenchFries,frenchFries,greenSalad,greenSalad,
            tomatoSalad,tomatoSalad,pokeBowl,pokeBowl,pumpkinSoup,pumpkinSoup,noodle,noodle,springRolls,
            springRolls,bakedSalmon,bakedSalmon,chickenCurry,chickenCurry,beefBurger,beefBurger,filetMignon,filetMignon};

        shuffle();
        topThree(); 
        populateCards();
    }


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
    
    private void shuffle(){
        Random random = new Random();
        for(int i =0; i < size; i++ ){
            int randomIndex = random.nextInt(size);
            swap(i,randomIndex);
        }
    }

    private void swap(int i , int j){
        Card tempCard = shuffledCards[i];
        shuffledCards[i] = shuffledCards[j];
        shuffledCards[j] = tempCard;
    }


    private void topThree(){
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

    private void populateCards(){
        for(int i =0; i < size; i++ ){
            cards.push(shuffledCards[i]);
        }
    }
}
