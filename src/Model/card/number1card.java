package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

import java.util.Objects;

public class number1card extends NumberCard{
    public number1card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * method:move only if u get 1
     * (set able to move true) and move value steps(1)
     * (uses movePawn)
     * @param pawn
     * @param table
     */
    public void start1(Pawn pawn, Table table){
        int position=pawn.getPawnPosition();
        int oldPosition=position;
        if(position==71||position==65)return;
        if(position==73){
            position=4;
            pawn.MovePawn(position);
        }else if(position==72){
            position=34;
            pawn.MovePawn(position);
        }else if(position==2){
            if(pawn.getColour().equals("red")){
                position=66;
                pawn.MovePawn(position);
            }else{
                position++;
                pawn.MovePawn(position);
            }
        }else if(position==32){
            if(pawn.getColour().equals("yellow")){
                position=60;
                pawn.MovePawn(position);
            }else{
                position++;
                pawn.MovePawn(position);
            }
        }else if(position==59){
            position=0;
            pawn.MovePawn(position);
        }else{
            position++;
            pawn.MovePawn(position);
        }
        Square oldSquare=table.getSquares(oldPosition);
        oldSquare.setEmpty(true);
        Square newSquare=table.getSquares(position);
        newSquare.pawnHere(pawn,table);
        movePawn(pawn,position,table);
    }
}
