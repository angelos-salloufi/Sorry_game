package Model.square;

public class slideEndSquare extends slideSquare{
    /**
     * sets colour+circle of the slide based
     * on position as well as sets position and empty
     * @param position
     */
    public slideEndSquare(int position){
        setSquarePosition(position);
        setEmpty(true);
    }
}
