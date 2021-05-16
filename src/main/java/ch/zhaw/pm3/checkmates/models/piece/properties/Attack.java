package ch.zhaw.pm3.checkmates.models.piece.properties;

import java.util.List;

/**
 * This class holds a list of properties of the attack capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Attack extends Movement {
    public Attack(List<DirectionAndRange> directionsAndRanges) {
        super(directionsAndRanges);
    }
}
