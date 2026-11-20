package Model.square;

import Model.player.Player;

public class safetyZoneSquare extends Square{
    Player player;
    /**
     * constructor that makes the safety zone square
     * by the player colour in the given position
     * @param position
     * @param pl
     */
    public safetyZoneSquare(int position,Player pl){
        setPlayer(pl);
        setSquarePosition(position);
        setEmpty(true);
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
