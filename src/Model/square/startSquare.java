package Model.square;

import Model.pawns.Pawn;

public class startSquare extends Square{
    Pawn pawn2;

    /**
     * this constructor sets the position of the start square
     * the colour,the 2 pawns and (since we have 2 pawns) sets the empty false
     * @param position
     * @param pawn1
     * @param pawn2
     */
    public startSquare(int position, Pawn pawn1, Pawn pawn2){
        setSquareColour("white");
        setSquarePosition(position);
        setEmpty(false);
        this.pawn2=pawn2;
        setPawn1(pawn1);
    }
}
