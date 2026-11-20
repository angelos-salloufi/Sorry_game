package Model.square;

public class slideInternalSquare extends slideSquare{
    /**
     * sets colour+line of the slide based
     * on position as well as sets position and empty
     * @param position
     */
    public slideInternalSquare(int position){
        setSquarePosition(position);
        setEmpty(true);
    }
}
