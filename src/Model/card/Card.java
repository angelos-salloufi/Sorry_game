package Model.card;

import Model.pawns.Pawn;
import Model.table.Table;
/**
 * Anything related to card effects on the board
 * @author Agg
 */
public interface Card {
    /**
     * getter for card type
     * @return
     */
    public String getCardType();

    /**
     * setter for card type
     * @param s
     */
    public void setCardType(String s);

    /**
     * the move pawn method responsible for moving a pawn on the table
     * after card effect e.g slide,2 pawns in the same position
     * (it synergizes with MovePawn)
     * @param pawn
     * @param table
     */
    public void movePawn(Pawn pawn,int position,Table table);
    public String toString();
}
