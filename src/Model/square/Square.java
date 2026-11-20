package Model.square;

import Model.pawns.Pawn;
import Model.table.Table;

/**
 * class square for whatever is happening
 * to the squares of the board
 * @author agg
 */
public abstract class Square {
    String colour;
    int position;
    boolean empty;
    Pawn pawn1;

    /**
     * colour setter
     * @param colour
     */
    public void setSquareColour(String colour){
        this.colour=colour;
    }
    /**
     * colour getter
     * @return
     */
    public String getSquareColour(){
        return this.colour;
    }

    /**
     * position setter
     * @param position
     */
    public void setSquarePosition(int position){
        this.position=position;
    }

    /**
     * position getter
     * @return
     */
    public int getSquarePosition(){
        return this.position;
    }

    /**
     * empty getter
     * @return
     */
    public boolean getEmpty(){
        return this.empty;
    }

    /**
     * empty setter
     * @param e
     */
    public void setEmpty(boolean e){
        this.empty=e;
    }

    /**
     * if a pawn came set empty false and
     * place the pawn in the pawn1 variable.
     * @param pawn1
     * @param table
     */
    public void pawnHere(Pawn pawn1, Table table){
        this.empty=false;
        this.pawn1=pawn1;
    }

    /**
     * pawn setter
     * @param p
     */
    public void setPawn1(Pawn p){
        this.pawn1=p;
    }

    /**
     * pawn setter
     * @return
     */
    public Pawn getPawn1(){return this.pawn1;}
}
