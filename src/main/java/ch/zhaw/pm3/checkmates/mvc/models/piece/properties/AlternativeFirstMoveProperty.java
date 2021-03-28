package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

import javafx.beans.property.SimpleObjectProperty;

/**
 * This class holds a property for the alternative first move of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class AlternativeFirstMoveProperty {
    private final SimpleObjectProperty<DirectionAndRangeProperty> directionAndRange;

    public AlternativeFirstMoveProperty(DirectionAndRangeProperty directionAndRange) {
        this.directionAndRange = new SimpleObjectProperty<>(directionAndRange);
    }

    /*
     * Getter method
     * */
    public DirectionAndRangeProperty getDirectionAndRange() {
        return directionAndRange.get();
    }

    /*
     * Setter method
     * */
    public void setDirectionAndRange(DirectionAndRangeProperty directionAndRange) {
        this.directionAndRange.set(directionAndRange);
    }

    /*
     * Property
     * */
    public SimpleObjectProperty<DirectionAndRangeProperty> directionAndRangeProperty() {
        return directionAndRange;
    }
}