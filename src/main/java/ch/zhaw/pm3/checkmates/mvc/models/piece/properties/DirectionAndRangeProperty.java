package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

/**
 * This class holds properties for the directions and range capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class DirectionAndRangeProperty {
    private DirectionProperty direction;
    private RangeProperty range;

    public DirectionAndRangeProperty(DirectionProperty direction, RangeProperty range) {
        this.direction = direction;
        this.range = range;
    }

    /*
     * Properties
     * */
    public DirectionProperty getDirection() {
        return direction;
    }

    public RangeProperty getRange() {
        return range;
    }

    /*
     * Setter methods
     * */
    public void setDirection(DirectionProperty direction) {
        this.direction = direction;
    }

    public void setRange(RangeProperty range) {
        this.range = range;
    }
}