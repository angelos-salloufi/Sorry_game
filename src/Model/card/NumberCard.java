package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

/**
 * class NumberCard for basic information
 * and action about number cards
 */
public class NumberCard implements Card{
    String cardType;
    int value;
    int timesPlayed;

    /**
     * constructor for assignment of each card
     * @param cardType
     * @param value
     */
    NumberCard(String cardType,int value){
        this.cardType=cardType;
        this.value=value;
        this.timesPlayed=0;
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
     * checks if the pawn is on the slide
     * if yes makes the necessary changes
     * @param pawn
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

    /**
     * value getter
     * @return
     */
    public int getValue(){
        return this.value;
    }

    /**
     * value setter
     * @param value
     */
    public void setValue(int value){
        this.value=value;
    }
    /**
     * times played setter
     */
    public void setTimesPlayed(int x){
        this.timesPlayed=x;
    }

    /**
     * times played getter
     * @return
     */
    public int getTimesPlayed(){return this.timesPlayed;}
    @Override public String toString(){
        return this.cardType;
    }
}
