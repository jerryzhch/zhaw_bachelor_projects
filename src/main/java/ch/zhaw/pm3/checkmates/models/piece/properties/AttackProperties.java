package ch.zhaw.pm3.checkmates.models.piece.properties;

import java.util.List;

/**
 * This class holds a list of properties of the attack capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class AttackProperties {
    private List<DirectionAndRangeProperty> directionsAndRanges;

    public AttackProperties(List<DirectionAndRangeProperty> directionAndRange) {
        this.directionsAndRanges = directionAndRange;
    }

    /*
     * Getter method
     * */
    public List<DirectionAndRangeProperty> getDirectionsAndRanges() {
        return directionsAndRanges;
    }

    /*
     * Setter method
     * */
    public void setDirectionsAndRanges(List<DirectionAndRangeProperty> directionsAndRanges) {
        this.directionsAndRanges = directionsAndRanges;
    }
}