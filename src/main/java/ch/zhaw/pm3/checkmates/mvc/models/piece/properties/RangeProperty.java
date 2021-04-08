package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

/**
 * This class holds a property of the range of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class RangeProperty {
    private final int min;
    private final int max;

    public RangeProperty(int min, int max) {
        this.min = min;
        this.max = max;
    }

    /*
     * Getter methods
     * */
    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }
}