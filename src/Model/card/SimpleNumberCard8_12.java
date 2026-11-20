package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class SimpleNumberCard8_12 extends NumberCard{
    public SimpleNumberCard8_12(String cardType, int value) {
        super(cardType, value);
    }

    /**
     *  move 8,12 steps or draw
     * @param pawn,table
     */
    public void simpleMove(Pawn pawn, Table table){
        int position=pawn.getPawnPosition();
        if(position==72||position==73)return;
        int cardValue=getValue(),oldPosition=position;
        if(position>=66&&position<=71)return;
        if(position>=60&&position<=65)return;
        if(cardValue==8){
            if((position>=52&&position<=59)){
                if(pawn.getColour().equals("red")){
                    if(position>=55){
                        position+=11;
                        pawn.MovePawn(position);
                    }else{
                        position-=52;
                        pawn.MovePawn(position);
                    }
                }else{
                    position-=52;
                    pawn.MovePawn(position);
                }
            }else if(position>=25&&position<=30) {
                if (pawn.getColour().equals("yellow")) {
                    position += 35;
                    pawn.MovePawn(position);
                }else{
                    position+=8;
                    pawn.MovePawn(position);
                }
            }else{
                position+=8;
                pawn.MovePawn(position);
            }
            Square oldSquare=table.getSquares(oldPosition);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position);
            newSquare.pawnHere(pawn,table);
            movePawn(pawn,position,table);
        }else if(cardValue==12){
            if(position>=48&&position<=59){
                if(pawn.getColour().equals("yellow")){
                    position-=48;
                    pawn.MovePawn(position);
                }else if(pawn.getColour().equals("red")){
                    if(position>=51&&position<=56){
                        position+=15;
                        pawn.MovePawn(position);
                    }else if(position>56){
                        position-=48;
                        pawn.MovePawn(position);
                    }else{
                        position-=48;
                        pawn.MovePawn(position);
                    }
                }
            }else if(position>=21&&position<=26){
                if(pawn.getColour().equals("yellow")){
                    position+=39;
                    pawn.MovePawn(position);
                }else{
                    position+=12;
                    pawn.MovePawn(position);
                }
            }else{
                position+=12;
                pawn.MovePawn(position);
            }
            Square oldSquare=table.getSquares(oldPosition);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position);
            newSquare.pawnHere(pawn,table);
            movePawn(pawn,position,table);
        }
    }
}
