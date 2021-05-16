package ch.zhaw.pm3.checkmates.models.piece.properties;


import java.util.List;

/**
 * This class holds a list of movements properties of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Movement {
    private List<DirectionAndRange> directionsAndRanges;

    public Movement(List<DirectionAndRange> directionsAndRanges) {
        this.directionsAndRanges = directionsAndRanges;
    }

    /*
     * Getter method
     * */
    public List<DirectionAndRange> getDirectionsAndRanges() {
        return directionsAndRanges;
    }

    public void setDirectionsAndRange(List<DirectionAndRange> directionsAndRanges) {
        this.directionsAndRanges = directionsAndRanges;
    }
}
