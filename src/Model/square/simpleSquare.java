package Model.square;


public class simpleSquare extends Square{
    /**
     * sets colour position status
     * @param position
     */
    public simpleSquare(int position){
        setSquareColour("white");
        setSquarePosition(position);
        setEmpty(true);
    }
}
