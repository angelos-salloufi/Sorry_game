package Model.deck;

import Model.card.*;
import java.util.Random;

/**
 * Deck class describes the deck of cards of the game
 * @author agg
 */
public class Deck {
    String[] deck=new String[44];
    /**Constructor.
     * <b>Postcondition</b>calls a method that initializes cards
     */
    public Deck(){
        init_cards();
    }
    /**
     * <b>Transformer:</b> Initializes and shuffles the 44 cards.
     * <b>Postcondition:</b> The cards have been initialized and shuffled.
     * can also shuffle the deck when the cards end
     */
    public void init_cards() {
        for(int i=0;i<4;i++)deck[i]="sorry";
        for(int i=4;i<8;i++)deck[i]="number1";
        for(int i=8;i<12;i++)deck[i]="number2";
        for(int i=12;i<16;i++)deck[i]="number2";
        for(int i=16;i<20;i++)deck[i]="number3";
        for(int i=20;i<24;i++)deck[i]="number4";
        for(int i=24;i<28;i++)deck[i]="number5";
        for(int i=28;i<32;i++)deck[i]="number8";
        for(int i=32;i<36;i++)deck[i]="number10";
        for(int i=36;i<40;i++)deck[i]="number11";
        for(int i=40;i<44;i++)deck[i]="number12";
        Random x=new Random();
        for(int i=43;i>0;i--){
            int y=x.nextInt(i+1);
            String temp=deck[i];
            deck[i]=deck[y];
            deck[y]=temp;
        }
    }
    /**
     * <b>Transformer:</b> Draw a card from the deck.
     * <b>Postcondition:</b> A card has been drawn from the deck.
     */
    public String drawCard(int cardRemaining){
        return deck[cardRemaining];
    }
}
