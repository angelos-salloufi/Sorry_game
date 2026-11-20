package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

/**
 * class sorryCard for the specific
 * operations of the sorry card
 */
public class SorryCard implements Card{
    String cardType;

    /**
     * sets cardtype and calls tradePossible method
     * to see if sorry card can be activated
     * @param CardType
     */
    public SorryCard(String CardType){
        this.cardType=CardType;
    }

    /**
     * cardtype getter
     * @return
     */
    @Override
    public String getCardType() {
        return this.cardType;
    }

    /**
     * cardtype setter
     * @param s
     */
    @Override
    public void setCardType(String s) {
        this.cardType=s;
    }

    /**
     * same us numberCard movePawn
     * @param pawn,position
     * @param table
     */
    @Override
    public void movePawn(Pawn pawn,int position, Table table) {
        if (position == 1 || position == 9) {
            if (!pawn.getColour().equals("red")) {
                while (!table.getSquares(position).getSquareColour().equals("red end slide")) {
                    int oldPosition = position;
                    position++;
                    Square oldSquare = table.getSquares(oldPosition);
                    oldSquare.setEmpty(true);
                    Square newSquare = table.getSquares(position);
                    Pawn oldPawn = newSquare.getPawn1();
                    if (!newSquare.getEmpty()) {
                        if (oldPawn.getColour().equals("red")) {
                            oldPawn.MovePawn(73);
                        } else { //yellow
                            oldPawn.MovePawn(72);
                        }
                    }
                    pawn.MovePawn(position);
                    newSquare.pawnHere(pawn, table);
                }
            }
        } else if (position == 16 || position == 24) {
            while (!table.getSquares(position).getSquareColour().equals("blue end slide")) {
                int oldPosition = position;
                position++;
                Square oldSquare = table.getSquares(oldPosition);
                oldSquare.setEmpty(true);
                Square newSquare = table.getSquares(position);
                Pawn oldPawn = newSquare.getPawn1();
                if (!newSquare.getEmpty()) {
                    if (oldPawn.getColour().equals("red")) {
                        oldPawn.MovePawn(73);
                    } else { //yellow
                        oldPawn.MovePawn(72);
                    }
                }
                pawn.MovePawn(position);
                newSquare.pawnHere(pawn, table);
            }
        } else if (position == 31 || position == 39) {
            if (!pawn.getColour().equals("yellow")) {
                while (!table.getSquares(position).getSquareColour().equals("yellow end slide")) {
                    int oldPosition = position;
                    position++;
                    Square oldSquare = table.getSquares(oldPosition);
                    oldSquare.setEmpty(true);
                    Square newSquare = table.getSquares(position);
                    Pawn oldPawn = newSquare.getPawn1();
                    if (!newSquare.getEmpty()) {
                        if (oldPawn.getColour().equals("red")) {
                            oldPawn.MovePawn(73);
                        } else { //yellow
                            oldPawn.MovePawn(72);
                        }
                    }
                    pawn.MovePawn(position);
                    newSquare.pawnHere(pawn, table);
                }
            }
        }else if(position==46||position==54){
            while (!table.getSquares(position).getSquareColour().equals("green end slide")) {
                int oldPosition = position;
                position++;
                Square oldSquare = table.getSquares(oldPosition);
                oldSquare.setEmpty(true);
                Square newSquare = table.getSquares(position);
                Pawn oldPawn = newSquare.getPawn1();
                if (!newSquare.getEmpty()) {
                    if (oldPawn.getColour().equals("red")) {
                        oldPawn.MovePawn(73);
                    } else { //yellow
                        oldPawn.MovePawn(72);
                    }
                }
                pawn.MovePawn(position);
                newSquare.pawnHere(pawn, table);
            }
        }
    }

    public void sorryEffect(Pawn pawn,Pawn enemypawn,Table table){
        int position=pawn.getPawnPosition();
        int enemyPosition= enemypawn.getPawnPosition();
        if(!(position==72||position==73))return;
        int oldPosition=position;
        if(pawn.getColour().equals("yellow")){
            if(!((enemyPosition>=66&&enemyPosition<=71)||(enemyPosition==72||enemyPosition==73))){
                enemypawn.MovePawn(73);
                pawn.MovePawn(enemyPosition);
            }
        }else{
            if(!((enemyPosition>=60&&enemyPosition<=65)||(enemyPosition==72||enemyPosition==73))){
                enemypawn.MovePawn(72);
                pawn.MovePawn(enemyPosition);
            }
        }
        movePawn(pawn,enemyPosition,table);
    }

    @Override public String toString(){
        return this.cardType;
    }
}
