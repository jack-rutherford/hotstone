package hotstone.main.deltaImp;

import java.util.Stack;

import hotstone.framework.Card;
import hotstone.framework.Player;
import hotstone.standard.CardImpl;
import hotstone.standard.StandardDeck;

public class DishDeck extends StandardDeck{
    
    public DishDeck(Player player){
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
}
