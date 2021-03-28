package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

/**
 * This class holds a property of the direction of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class DirectionProperty {
    private final int x;
    private final int y;

    public DirectionProperty(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /*
     * Getter methods
     * */
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}