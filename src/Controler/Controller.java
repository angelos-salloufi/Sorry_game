package Controler;

import Model.card.*;
import Model.deck.Deck;
import Model.pawns.Pawn;
import Model.player.Player;
import Model.player.Team;
import Model.table.Table;
import Model.turn.Turn;
import View.GUI;

import java.util.Random;

/**
 * Controller is the master of the game and controls all
 * the operations executed
 * @author Agg
 */

public class Controller {
    boolean gameFinished;
    String winner;
    int cardsRemaining;
    Deck allCards=new Deck();
    Table table1;
    Pawn pawn1=new Pawn("red",73,1);
    Pawn pawn2=new Pawn("red",73,2);
    Pawn pawn3=new Pawn("yellow",72,1);
    Pawn pawn4=new Pawn("yellow",72,2);
    Random random=new Random();
    GUI view=new GUI();
    Turn turn=new Turn(2);
    /**
     * <b>constructor</b>: Constructs a new Controller and sets the game as
     * eligible to start .<br />
     * <b>postcondition</b>: constructs a new Controller,with new 2 players,is responsible
     * for creating a new game and initializing it.
     */
    public Controller() throws InterruptedException {
        gameFinished=false;
        allCards.init_cards();
        cardsRemaining=43;//44 cards but counting from 0
        Team team1=new Team("team1");
        Team team2=new Team("team2");
        Player P1=new Player("red man",team1,"red",pawn1,pawn2);
        Player P2=new Player("yellow man",team2,"yellow",pawn3,pawn4);
        table1=new Table(P1,P2);
        view.initComponents();
        int x=random.nextInt(2);
        while(!gameFinished){
            if(cardsRemaining==-1){
                cardsRemaining=43;
                allCards.init_cards();
            }
            if(x%2==1){
                P1.setTurnToPlay(true);
                turn.setPlayer1(P1);
                view.waitForCardPress();
                String drawnCardType=allCards.drawCard(cardsRemaining);
                if(drawnCardType.equals("sorry")){
                    view.cardUpdater(drawnCardType);
                    SorryCard drawn_card=new SorryCard("sorry");
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"drawn sorry\npick pawn",pawn1,pawn2);
                    Pawn pickedEnemyPawn=view.choiceHelper2(P1,"pick enemy pawn",pawn3,pawn4);
                    drawn_card.sorryEffect(pickedOwnPawn,pickedEnemyPawn,table1);
                    view.updatePawn(pickedEnemyPawn,pickedEnemyPawn.getPawnPosition());
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number1")){
                    view.cardUpdater(drawnCardType);
                    number1card drawn_card=new number1card("number1",1);
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"drawn number1\npick pawn",pawn1,pawn2);
                    drawn_card.start1(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number2")){
                    view.cardUpdater(drawnCardType);
                    number2card drawn_card=new number2card("number2",2);
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"drawn number2\npick pawn",pawn1,pawn2);
                    drawn_card.playAgain(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    x++;
                }else if(drawnCardType.equals("number3")){
                    view.cardUpdater(drawnCardType);
                    SimpleNumberCard3_5 drawn_card=new SimpleNumberCard3_5("number3",3);
                    view.draw357(P1,3);
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    drawn_card.simpleMove(pawn1,pawn2,table1);
                    view.updatePawn(pawn1,pawn1.getPawnPosition());
                    view.updatePawn(pawn2,pawn2.getPawnPosition());
                }else if(drawnCardType.equals("number4")){
                    view.cardUpdater(drawnCardType);
                    number4card drawn_card=new number4card("number4",4);
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"drawn number4\npick pawn",pawn1,pawn2);
                    drawn_card.moveBackwards(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number5")){
                    view.cardUpdater(drawnCardType);
                    SimpleNumberCard3_5 drawn_card=new SimpleNumberCard3_5("number5",5);
                    view.draw357(P1,5);
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    drawn_card.simpleMove(pawn1,pawn2,table1);
                    view.updatePawn(pawn1,pawn1.getPawnPosition());
                    view.updatePawn(pawn2,pawn2.getPawnPosition());
                }else if(drawnCardType.equals("number7")){
                    view.cardUpdater(drawnCardType);
                    number7card drawn_card=new number7card("number7",7);
                    view.draw357(P1,7);
                    int moves1= 7;
                    int moves2= 0;
                    drawn_card.shareMoves(pawn1,pawn2,moves1,moves2,table1);
                    view.updatePawn(pawn1,pawn1.getPawnPosition());
                    view.updatePawn(pawn2,pawn2.getPawnPosition());
                }else if(drawnCardType.equals("number8")){
                    view.cardUpdater(drawnCardType);
                    int pick=view.choiceHelper(P1,"drawn number8\npick option 1 for moving 8 squares\npick option 2 for drawing again:");
                    if(pick==1){
                        SimpleNumberCard8_12 drawn_card=new SimpleNumberCard8_12("number8",8);
                        Pawn pickedOwnPawn=view.choiceHelper2(P1,"pick pawn",pawn1,pawn2);
                        drawn_card.simpleMove(pickedOwnPawn,table1);
                        view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    }else{
                        x++;
                    }
                }else if(drawnCardType.equals("number10")){
                    view.cardUpdater(drawnCardType);
                    number10card drawn_card=new number10card("number10",10);
                    int ch=view.choiceHelper(P1,"drawn number10\npick option 1 to go forward 10 squares  \npick option 2 to go backwards 1:");
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"pick pawn",pawn1,pawn2);
                    drawn_card.forwardOrBackward(pickedOwnPawn,table1,ch);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number11")){
                    view.cardUpdater(drawnCardType);
                    number11card drawn_card=new number11card("number11",11);
                    Pawn pickedOwnPawn=view.choiceHelper2(P1,"drawn number11\npick pawn",pawn1,pawn2);
                    Pawn pickedEnemyPawn=view.choiceHelper2(P1,"pick enemy pawn",pawn3,pawn4);
                    int fc=view.choiceHelper(P1,"pick option 1 to go forward 11 squares\noption 2 to switch positions and fold to fold:");
                    drawn_card.pawnSwitch_move(pickedOwnPawn,pickedEnemyPawn,fc, table1);
                    if(fc==2)view.updatePawn(pickedEnemyPawn,pickedEnemyPawn.getPawnPosition());
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number12")){
                    view.cardUpdater(drawnCardType);
                    int pick=view.choiceHelper(P1,"drawn number12\noption 1 to go forward 12 squares\noption 2 to draw again:");
                    if(pick==1){
                        SimpleNumberCard8_12 drawn_card=new SimpleNumberCard8_12("number12",12);
                        Pawn pickedOwnPawn=view.choiceHelper2(P1,"pick pawn",pawn1,pawn2);
                        drawn_card.simpleMove(pickedOwnPawn,table1);
                        view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    }else{
                        x++;
                    }
                }
                P1.setTurnToPlay(false);
            }else{
                P2.setTurnToPlay(true);
                turn.setPlayer1(P2);
                view.waitForCardPress();
                String drawnCardType=allCards.drawCard(cardsRemaining);
                if(drawnCardType.equals("sorry")){
                    view.cardUpdater(drawnCardType);
                    SorryCard drawn_card=new SorryCard("sorry");
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"drawn sorry\npick pawn",pawn3,pawn4);
                    Pawn pickedEnemyPawn=view.choiceHelper2(P2,"pick enemy pawn",pawn1,pawn2);
                    drawn_card.sorryEffect(pickedOwnPawn,pickedEnemyPawn,table1);
                    view.updatePawn(pickedEnemyPawn,pickedEnemyPawn.getPawnPosition());
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number1")){
                    view.cardUpdater(drawnCardType);
                    number1card drawn_card=new number1card("number1",1);
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"drawn number1\npick pawn",pawn3,pawn4);
                    drawn_card.start1(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number2")){
                    view.cardUpdater(drawnCardType);
                    number2card drawn_card=new number2card("number2",2);
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"drawn number2\npick pawn",pawn3,pawn4);
                    drawn_card.playAgain(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    x++;
                }else if(drawnCardType.equals("number3")){
                    view.cardUpdater(drawnCardType);
                    SimpleNumberCard3_5 drawn_card=new SimpleNumberCard3_5("number3",3);
                    view.draw357(P2,3);
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    drawn_card.simpleMove(pawn3,pawn4,table1);
                    view.updatePawn(pawn3,pawn3.getPawnPosition());
                    view.updatePawn(pawn4,pawn4.getPawnPosition());
                }else if(drawnCardType.equals("number4")){
                    view.cardUpdater(drawnCardType);
                    number4card drawn_card=new number4card("number4",4);
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"drawn number4\npick pawn",pawn3,pawn4);
                    drawn_card.moveBackwards(pickedOwnPawn,table1);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number5")){
                    view.cardUpdater(drawnCardType);
                    SimpleNumberCard3_5 drawn_card=new SimpleNumberCard3_5("number5",5);
                    view.draw357(P2,5);
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    drawn_card.simpleMove(pawn3,pawn4,table1);
                    view.updatePawn(pawn3,pawn3.getPawnPosition());
                    view.updatePawn(pawn4,pawn4.getPawnPosition());
                }else if(drawnCardType.equals("number7")){
                    view.cardUpdater(drawnCardType);
                    number7card drawn_card=new number7card("number7",7);
                    view.draw357(P2,7);
                    int moves1= 0;
                    int moves2= 7;
                    drawn_card.shareMoves(pawn3,pawn4,moves1,moves2,table1);
                    view.updatePawn(pawn3,pawn4.getPawnPosition());
                    view.updatePawn(pawn3,pawn4.getPawnPosition());
                }else if(drawnCardType.equals("number8")){
                    view.cardUpdater(drawnCardType);
                    int pick=view.choiceHelper(P2,"drawn number8\npick option 1 for moving 8 squares\npick option 2 for drawing again:");
                    if(pick==1){
                        SimpleNumberCard8_12 drawn_card=new SimpleNumberCard8_12("number8",8);
                        Pawn pickedOwnPawn=view.choiceHelper2(P2,"pick pawn",pawn3,pawn4);
                        drawn_card.simpleMove(pickedOwnPawn,table1);
                        view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    }else{
                        x++;
                    }
                }else if(drawnCardType.equals("number10")){
                    view.cardUpdater(drawnCardType);
                    number10card drawn_card=new number10card("number10",10);
                    int ch=view.choiceHelper(P2,"drawn number10\npick option 1 to go forward 10 squares  \npick option 2 to go backwards 1:");
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"pick pawn",pawn3,pawn4);
                    drawn_card.forwardOrBackward(pickedOwnPawn,table1,ch);
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number11")){
                    view.cardUpdater(drawnCardType);
                    number11card drawn_card=new number11card("number11",11);
                    Pawn pickedOwnPawn=view.choiceHelper2(P2,"drawn number11\npick pawn",pawn3,pawn4);
                    Pawn pickedEnemyPawn=view.choiceHelper2(P2,"pick enemy pawn",pawn1,pawn2);
                    int fc=view.choiceHelper(P2,"pick option 1 to go forward 11 squares\noption 2 to switch positions and fold to fold:");
                    drawn_card.pawnSwitch_move(pickedOwnPawn,pickedEnemyPawn,fc, table1);
                    if(fc==2)view.updatePawn(pickedEnemyPawn,pickedEnemyPawn.getPawnPosition());
                    view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                }else if(drawnCardType.equals("number12")){
                    view.cardUpdater(drawnCardType);
                    int pick=view.choiceHelper(P2,"drawn number12\noption 1 to go forward 12 squares\noption 2 to draw again:");
                    if(pick==1){
                        SimpleNumberCard8_12 drawn_card=new SimpleNumberCard8_12("number12",12);
                        Pawn pickedOwnPawn=view.choiceHelper2(P2,"pick pawn",pawn3,pawn4);
                        drawn_card.simpleMove(pickedOwnPawn,table1);
                        view.updatePawn(pickedOwnPawn,pickedOwnPawn.getPawnPosition());
                    }else{
                        x++;
                    }
                }
                P2.setTurnToPlay(false);
            }
            cardsRemaining--;
            x++;
            view.informUsersWhenToDraw();
            if(pawn1.getPawnPosition()==71&&pawn2.getPawnPosition()==71){
                gameFinished=true;
                winner=P1.getName();
                view.announceWinner(winner);
            }
            if(pawn3.getPawnPosition()==65&&pawn4.getPawnPosition()==65){
                gameFinished=true;
                winner=P2.getName();
                view.announceWinner(winner);
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Controller c=new Controller();
    }
}