package Model.card;

import Model.pawns.Pawn;
import Model.square.Square;
import Model.table.Table;

public class number11card extends NumberCard{
    public number11card(String cardType, int value) {
        super(cardType, value);
    }

    /**
     * move 11 steps or switch with enemy pawn positions
     * (uses movePawn)
     * @param pawn
     * @param enemypawn
     * @param table
     */
    public void pawnSwitch_move(Pawn pawn, Pawn enemypawn,int choice, Table table){
        int position=pawn.getPawnPosition();
        int enemyPosition= enemypawn.getPawnPosition();
        if(position==71||position==65)return;
        if(position==72||position==73)return;
        int oldPosition=position;
        if(choice==1){  //1= +11,2=switch,3=fold
            if(position>=52&&position<=57){
                if(pawn.getColour().equals("red")){
                    position+=14;
                    pawn.MovePawn(position);
                }else{
                    position-=49;
                    pawn.MovePawn(position);
                }
            }else if(position>=49&&position<=59){
                position-=49;
                pawn.MovePawn(position);
            }else if(position>=22&&position<=27){
                if(pawn.getColour().equals("yellow")){
                    position+=38;
                    pawn.MovePawn(position);
                }else{
                    position+=11;
                    pawn.MovePawn(position);
                }
            }else{
                position+=11;
                pawn.MovePawn(position);
            }
            Square oldSquare=table.getSquares(oldPosition);
            oldSquare.setEmpty(true);
            Square newSquare=table.getSquares(position);
            newSquare.pawnHere(pawn,table);
            movePawn(pawn,position,table);
        }else if(choice==2){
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
    }
}
