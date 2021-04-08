package ch.zhaw.pm3.checkmates.models.piece.properties;

/**
 * This class holds properties for the directions and range capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class DirectionAndRange {
    private Direction direction;
    private Range range;

    public DirectionAndRange(Direction direction, Range range) {
        this.direction = direction;
        this.range = range;
    }

    /*
     * Properties
     * */
    public Direction getDirection() {
        return direction;
    }

    public Range getRange() {
        return range;
    }
}