package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class number2card extends NumberCard{
    public number2card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * moves you from starting square and you
     * can play again
     * (uses movePawn)
     * @param pawn
     * @param table
     */
    public void playAgain(Pawn pawn, Table table){
        int position=pawn.getPawnPosition();
        if(position==71||position==65)return;
        if(position==70||position==64)return;
        int oldPosition=position;
        if(position==73){
            position=4;
            pawn.MovePawn(position);
        }else if(position==72){
            position=34;
            pawn.MovePawn(position);
        }else if(position==1){
            if(pawn.getColour().equals("red")){
                position=66;
                pawn.MovePawn(position);
            }else{
                position+=2;
                pawn.MovePawn(position);
            }
        }else if(position==2){
            if(pawn.getColour().equals("red")){
                position=67;
                pawn.MovePawn(position);
            }else{
                position+=2;
                pawn.MovePawn(position);
            }
        }else if(position==32){
            if(pawn.getColour().equals("yellow")){
                position=61;
                pawn.MovePawn(position);
            }else{
                position+=2;
                pawn.MovePawn(position);
            }
        }else if(position==31){
            if(pawn.getColour().equals("yellow")){
                position=60;
                pawn.MovePawn(position);
            }else{
                position+=2;
                pawn.MovePawn(position);
            }
        }else if(position==59){
            position=1;
            pawn.MovePawn(position);
        }else if(position==58){
            position=0;
            pawn.MovePawn(position);
        }else{
            position+=2;
            pawn.MovePawn(position);
        }
        Square oldSquare=table.getSquares(oldPosition);
        oldSquare.setEmpty(true);
        Square newSquare=table.getSquares(position);
        newSquare.pawnHere(pawn,table);
        movePawn(pawn,position,table);
    }
}
