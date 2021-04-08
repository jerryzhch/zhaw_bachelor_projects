package ch.zhaw.pm3.checkmates.models.piece.properties;

import java.util.List;

/**
 * This class holds a list of properties of the attack capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Attack {
    private List<DirectionAndRange> directionsAndRanges;

    public Attack(List<DirectionAndRange> directionsAndRanges) {
        this.directionsAndRanges = directionsAndRanges;
    }

    /*
     * Getter method
     * */
    public List<DirectionAndRange> getDirectionsAndRanges() {
        return directionsAndRanges;
    }
}
