package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * This class holds a list of movements properties of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class MovementProperties extends BaseProperty  {
    SimpleListProperty<DirectionAndRangeProperty> directionsAndRanges;

    public MovementProperties(List<DirectionAndRangeProperty> directionsAndRanges) {
        this.directionsAndRanges = new SimpleListProperty<>(FXCollections.observableArrayList(directionsAndRanges));
    }

    /*
     * Getter method
     * */
    public ObservableList<DirectionAndRangeProperty> getDirectionsAndRanges() {
        return directionsAndRanges.get();
    }

    /*
     * Property
     * */
    public SimpleListProperty<DirectionAndRangeProperty> directionsAndRangesProperty() {
        return directionsAndRanges;
    }

    /*
     * Setter method
     * */
    public void setDirectionsAndRanges(ObservableList<DirectionAndRangeProperty> directionsAndRanges) {
        this.directionsAndRanges.set(directionsAndRanges);
    }
}