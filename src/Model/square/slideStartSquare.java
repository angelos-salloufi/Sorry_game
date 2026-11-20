package Model.square;

import Model.pawns.Pawn;
import Model.player.Player;

public class slideStartSquare extends slideSquare{
    /**
     * sets colour+arrow of the slide based
     * on position as well as sets position and empty
     * @param position
     */
    public slideStartSquare(int position){
        setSquarePosition(position);
        setEmpty(true);
    }
}
