package hotstone.main.deltaImp;

import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.GameConstants;
import hotstone.standard.StandardDeck;

public class DishDeck extends StandardDeck{
    
    public DishDeck(Player player){
        cards = new Stack<>();
        
        Card brownRice = new CardImpl(GameConstants.BROWN_RICE_CARD,1,1,2, player);
        Card frenchFries= new CardImpl(GameConstants.FRENCH_FRIES_CARD,1, 2, 1, player);
        Card greenSalad = new CardImpl(GameConstants.GREEN_SALAD_CARD,2,2,3,player);
        Card tomatoSalad = new CardImpl(GameConstants.TOMATO_SALAD_CARD,2,3,2,player);
        Card pokeBowl = new CardImpl(GameConstants.POKE_BOWL_CARD,3,2,4,player);
        Card pumpkinSoup = new CardImpl(GameConstants.PUMPKIN_SOUP_CARD, 4, 2, 7, player);
        Card noodle = new CardImpl(GameConstants.NOODLE_SOUP_CARD,4,5,3,player);
        Card springRolls = new CardImpl(GameConstants.SPRING_ROLLS_CARD, 5, 3, 7, player);
        Card bakedSalmon = new CardImpl(GameConstants.BAKED_SALMON_CARD,5,8,2,player);
        Card chickenCurry = new CardImpl(GameConstants.CHICKEN_CURRY_CARD, 6, 8, 4, player);
        Card beefBurger = new CardImpl(GameConstants.BEEF_BURGER_CARD, 6, 5, 6,player);
        Card filetMignon = new CardImpl(GameConstants.FILET_MIGNON_CARD,7,9,5,player);
        
        shuffledCards = new Card[] {brownRice,brownRice,frenchFries,frenchFries,greenSalad,greenSalad,
            tomatoSalad,tomatoSalad,pokeBowl,pokeBowl,pumpkinSoup,pumpkinSoup,noodle,noodle,springRolls,
            springRolls,bakedSalmon,bakedSalmon,chickenCurry,chickenCurry,beefBurger,beefBurger,filetMignon,filetMignon};

        shuffle();
        topThree(); 
        populateCards();
    }
}
