package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class SimpleNumberCard3_5 extends NumberCard{
    public SimpleNumberCard3_5(String cardType, int value) {
        super(cardType, value);
    }


    /**
     * move all pawns value steps if 3 or 5
     * @param pawn
     * @param pawn2
     */
    public void simpleMove(Pawn pawn, Pawn pawn2, Table table){
        int position=pawn.getPawnPosition();
        int position2=pawn2.getPawnPosition();
        boolean p1=position==72||position==73||position==71||position==65,p2=position2==72||position2==73||position2==71||position2==65;
        if(p1&&p2)return;
        int cardValue=getValue(),oldPosition=position,oldPosition2=position2;
        if(cardValue==3){
            if(!p1){
                if(!(position==69||position==70||position==63||position==64)) {
                    if(position>=57&&position<=59){
                        position=position-57;
                        pawn.MovePawn(position);
                    }else if(position<=2){
                        if(pawn.getColour().equals("red")){
                            position=position+66;
                            pawn.MovePawn(position);
                        }else{
                            position+=3;
                            pawn.MovePawn(position);
                        }
                    }else if(position>=30&&position<=32){
                        if(pawn.getColour().equals("yellow")){
                            position+=30;
                            pawn.MovePawn(position);
                        }else{
                            position+=3;
                            pawn.MovePawn(position);
                        }
                    }else{
                        position+=3;
                        pawn.MovePawn(position);
                    }
                    Square oldSquare=table.getSquares(oldPosition);
                    oldSquare.setEmpty(true);
                    Square newSquare=table.getSquares(position);
                    newSquare.pawnHere(pawn,table);
                    movePawn(pawn,position,table);
                }
            }
            if(!p2){
                if(!(position2==69||position2==70||position2==63||position2==64)) {
                    if(position2>=57&&position2<=59){
                        position2=position2-57;
                        pawn2.MovePawn(position2);
                    }else if(position2<=2){
                        if(pawn2.getColour().equals("red")){
                            position2=position2+66;
                            pawn2.MovePawn(position2);
                        }else{
                            position2+=3;
                            pawn2.MovePawn(position2);
                        }
                    }else if(position2>=30&&position2<=32){
                        if(pawn2.getColour().equals("yellow")){
                            position2+=30;
                            pawn2.MovePawn(position2);
                        }else{
                            position2+=3;
                            pawn2.MovePawn(position2);
                        }
                    }else{
                        position2+=3;
                        pawn2.MovePawn(position2);
                    }
                    Square oldSquare=table.getSquares(oldPosition2);
                    oldSquare.setEmpty(true);
                    Square newSquare=table.getSquares(position2);
                    newSquare.pawnHere(pawn2,table);
                    movePawn(pawn2,position2,table);
                }
            }
        }else if(cardValue==5){
            if(!p1){
                if(position>=61&&pawn.getColour().equals("yellow"))return;
                if(position < 67 || position > 71){
                    if(position==58){
                        if(pawn.getColour().equals("red")){
                            position=66;
                            pawn.MovePawn(position);
                        }else{
                            position=3;
                            pawn.MovePawn(position);
                        }
                    }else if(position==59){
                        if(pawn.getColour().equals("red")){
                            position=67;
                            pawn.MovePawn(position);
                        }else{
                            position=4;
                            pawn.MovePawn(position);
                        }
                    }else if(position>=55&&position<=57){
                        position-=55;
                        pawn.MovePawn(position);
                    }else if(position<=2){
                        if(pawn.getColour().equals("red")){
                            position+=68;
                            pawn.MovePawn(position);
                        }else{
                            position+=5;
                            pawn.MovePawn(position);
                        }
                    }else if(position>=28&&position<=32){
                        if(pawn.getColour().equals("yellow")){
                            position+=32;
                            pawn.MovePawn(position);
                        }else{
                            position+=5;
                            pawn.MovePawn(position);
                        }
                    }else{
                        position+=5;
                        pawn.MovePawn(position);
                    }
                    Square oldSquare=table.getSquares(oldPosition);
                    oldSquare.setEmpty(true);
                    Square newSquare=table.getSquares(pawn.getPawnPosition());
                    newSquare.pawnHere(pawn,table);
                    movePawn(pawn,position,table);
                }
            }
            if(!p2){
                if(position>=61&&pawn.getColour().equals("yellow"))return;
                if(position2<61||position2>65){
                    if(position2==58){
                        if(pawn2.getColour().equals("red")){
                            position2=66;
                            pawn2.MovePawn(position2);
                        }else{
                            position2=3;
                            pawn2.MovePawn(position2);
                        }
                    }else if(position2==59){
                        if(pawn2.getColour().equals("red")){
                            position2=67;
                            pawn2.MovePawn(position2);
                        }else{
                            position2=4;
                            pawn2.MovePawn(position2);
                        }
                    }else if(position2>=55&&position2<=57){
                        position2-=55;
                        pawn2.MovePawn(position2);
                    }else if(position2<=2){
                        if(pawn2.getColour().equals("red")){
                            position2+=68;
                            pawn2.MovePawn(position2);
                        }else{
                            position2+=5;
                            pawn2.MovePawn(position2);
                        }
                    }else if(position2>=28&&position2<=32){
                        if(pawn2.getColour().equals("yellow")){
                            position2+=32;
                            pawn2.MovePawn(position2);
                        }else{
                            position2+=5;
                            pawn2.MovePawn(position2);
                        }
                    }else{
                        position2+=5;
                        pawn2.MovePawn(position2);
                    }
                    Square oldSquare=table.getSquares(oldPosition2);
                    oldSquare.setEmpty(true);
                    Square newSquare=table.getSquares(pawn2.getPawnPosition());
                    newSquare.pawnHere(pawn2,table);
                    movePawn(pawn2,position2,table);
                }
            }
        }
    }
}
