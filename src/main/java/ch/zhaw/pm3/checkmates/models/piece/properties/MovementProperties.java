package ch.zhaw.pm3.checkmates.models.piece.properties;


import java.util.List;

/**
 * This class holds a list of movements properties of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class MovementProperties {
    List<DirectionAndRangeProperty> directionsAndRanges;

    public MovementProperties(List<DirectionAndRangeProperty> directionsAndRanges) {
        this.directionsAndRanges = directionsAndRanges;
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