package Model.pawns;

import Model.square.Square;
import Model.table.Table;

/**
 * class pawn for its position and status
 * @author agg
 */
public class Pawn {
    int pawnPosition;
    boolean active;
    String colour;
    int pawnNumber;

    /**
     * set pawnPosition at the start square and status active
     * @param colour so it knows which side to put the pawn
     * at the beginning of the game and what colour to display
     */
    public Pawn(String colour,int pawnPosition,int pawnNumber){
        this.active=true;
        this.colour=colour;
        this.pawnPosition=pawnPosition;
        this.pawnNumber=pawnNumber;
    }

    /**
     * colour getter
     * @return
     */
    public String getColour(){
        return this.colour;
    }

    /**
     * this method is responsible for moving the pawn at any square of the board required
     * @param pawnPosition
     */
    public void MovePawn(int pawnPosition){
        this.pawnPosition=pawnPosition;
    }
    public int getPawnPosition(){return this.pawnPosition;}
    public int getPawnNumber() {return this.pawnNumber;}
    public void setPawnPosition(int position){
        this.pawnPosition=position;
    }
}
