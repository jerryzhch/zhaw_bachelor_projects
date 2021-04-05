package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * This class holds a list of properties of the attack capabilities of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class AttackProperties extends BaseProperty {
    private final SimpleListProperty<DirectionAndRangeProperty> directionsAndRanges;

    public AttackProperties(List<DirectionAndRangeProperty> directionAndRange) {
        this.directionsAndRanges = new SimpleListProperty<>(FXCollections.observableArrayList(directionAndRange));
    }

    /*
     * Getter method
     * */
    public ObservableList<DirectionAndRangeProperty> getDirectionsAndRanges() {
        return directionsAndRanges.get();
    }

    /*
     * Setter method
     * */
    public void setDirectionsAndRanges(ObservableList<DirectionAndRangeProperty> directionsAndRanges) {
        this.directionsAndRanges.set(directionsAndRanges);
    }

    /*
     * Property
     * */
    public SimpleListProperty<DirectionAndRangeProperty> directionsAndRangesProperty() {
        return directionsAndRanges;
    }
}