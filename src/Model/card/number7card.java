package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class number7card extends NumberCard{
    public number7card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * checks if the shared moves add up to 7 and can be played
     * and executes it
     * (uses movePawn)
     * @param pawn1
     * @param pawn2
     * @param i move for pawn1
     * @param j move for pawn2
     * @param table
     */
    public void shareMoves(Pawn pawn1, Pawn pawn2, int i, int j, Table table){
        if(i+j!=7)return;
        int position=pawn1.getPawnPosition();
        int oldPosition=position;
        int position2=pawn2.getPawnPosition();
        int oldPosition2=position2;
        boolean p1=position==72||position==73,p2=position2==72||position2==73;
        if(p1&&p2)return;
        if(p1==false&&p2==true){
            if(position==0&&pawn1.getColour().equals("red")){
                position=70;
                pawn1.MovePawn(position);
            }else if(position==1&&pawn1.getColour().equals("red")){
                position=71;
                pawn1.MovePawn(position);
            }else if(position>=56&&position<=59&&pawn1.getColour().equals("red")){
                position+=10;
                pawn1.MovePawn(position);
            }else if(position>=53&&position<=59){
                position-=53;
                pawn1.MovePawn(position);
            }else if(position>=26&&position<=31&&pawn1.getColour().equals("yellow")){
                position+=34;
                pawn1.MovePawn(position);
            }else{
                position+=7;
                pawn1.MovePawn(position);
            }
            Square oldSquare=table.getSquares(oldPosition);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position);
            newSquare.pawnHere(pawn1,table);
            movePawn(pawn1,position,table);
        }else if(p1==true&&p2==false){
            if(position2==0&&pawn2.getColour().equals("red")){
                position2=70;
                pawn2.MovePawn(position2);
            }else if(position2==1&&pawn2.getColour().equals("red")){
                position2=71;
                pawn2.MovePawn(position2);
            }else if(position2>=56&&position2<=59&&pawn2.getColour().equals("red")){
                position2+=10;
                pawn2.MovePawn(position2);
            }else if(position2>=53&&position2<=59){
                position2-=53;
                pawn2.MovePawn(position2);
            }else if(position2>=26&&position2<=31&&pawn2.getColour().equals("yellow")){
                position2+=34;
                pawn2.MovePawn(position2);
            }else{
                position2+=7;
                pawn2.MovePawn(position2);
            }
            Square oldSquare=table.getSquares(oldPosition2);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position2);
            newSquare.pawnHere(pawn2,table);
            movePawn(pawn2,position2,table);
        }else{
            if(position>=54&&position<=59&&position+i>59){
                position=(position+i)-60;
                pawn1.MovePawn(position);
            }else{
                position+=i;
                pawn1.MovePawn(position);
            }
            Square oldSquare=table.getSquares(oldPosition);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position);
            newSquare.pawnHere(pawn1,table);
            movePawn(pawn1,position,table);
            if(position2>=54&&position2<=59&&position2+j>59){
                position2=(position2+j)-60;
                pawn2.MovePawn(position2);
            }else{
                position2+=j;
                pawn2.MovePawn(position2);
            }
            Square oldSquare2=table.getSquares(oldPosition2);
            oldSquare2.setEmpty(true);
            Square newSquare2=table.getSquares(position2);
            newSquare2.pawnHere(pawn2,table);
            movePawn(pawn2,position2,table);
        }
    }
}
