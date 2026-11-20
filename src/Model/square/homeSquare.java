package Model.square;

import Model.pawns.Pawn;
import Model.player.Player;

public class homeSquare extends Square{
    /**
     * sets colour position status.
     * @param position
     */
    public homeSquare(int position){
        setSquareColour("white");
        setSquarePosition(position);
        setEmpty(true);
    }
}
