package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class number4card extends NumberCard{
    public number4card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * move value(4) steps BUT backwards...
     * (uses movePawn)
     * @param pawn
     * @param table
     */
    public void moveBackwards(Pawn pawn, Table table){
        int position=pawn.getPawnPosition();
        if(position==71||position==65)return;
        if(position==72||position==73)return;
        int oldPosition=position;
        if(position<=3){
            position=60-(4-position);
            pawn.MovePawn(position);
        }else if(position<=63&&position>=60){
            position=32-(63-position);
            pawn.MovePawn(position);
        }else if(position==66){
            position=59;
            pawn.MovePawn(position);
        }else if(position<=69&&position>=67){
            position=2-(69-position);
            pawn.MovePawn(position);
        }else{
            position-=4;
            pawn.MovePawn(position);
        }
        Square oldSquare=table.getSquares(oldPosition);
        oldSquare.setEmpty(true);
        Square newSquare=table.getSquares(position);
        newSquare.pawnHere(pawn,table);
        movePawn(pawn,position,table);
    }
}
