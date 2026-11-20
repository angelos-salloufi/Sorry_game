package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class number10card extends NumberCard{
    public number10card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * play 10 moves forward or 1 backward(mandatory)
     * (uses movePawn)
     * @param pawn
     * @param table
     */
    public void forwardOrBackward(Pawn pawn, Table table,int choice){
        int position=pawn.getPawnPosition();
        if(position==71||position==65)return;
        if(position==72||position==73)return;
        int oldPosition=position;
        if(choice==1){   //1=go forward 10
            if(position==59){
                position=9;
                pawn.MovePawn(position);
            }else if(position>=53&&position<=58){
                if(pawn.getColour().equals("red")){
                    position+=13;
                    pawn.MovePawn(position);
                }else{
                    position-=50;
                    pawn.MovePawn(position);
                }
            }else if(position>=50){
                position-=50;
                pawn.MovePawn(position);
            }else if(position>=23&&position<=28&&pawn.getColour().equals("yellow")){
                position+=37;
                pawn.MovePawn(position);
            }else{
                position+=10;
                pawn.MovePawn(position);
            }
        }else{
            if(position==0){
                position=59;
                pawn.MovePawn(position);
            }else{
                position--;
                pawn.MovePawn(position);
            }

        }
        Square oldSquare=table.getSquares(oldPosition);
        oldSquare.setEmpty(true);
        Square newSquare=table.getSquares(position);
        newSquare.pawnHere(pawn,table);
        movePawn(pawn,position,table);
    }
}
