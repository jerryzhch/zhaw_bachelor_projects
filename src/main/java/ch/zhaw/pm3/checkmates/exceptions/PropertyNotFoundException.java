package ch.zhaw.pm3.checkmates.exceptions;

import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.BaseProperty;

/**
 * An Exception
 * @author nitscman
 */
public class PropertyNotFoundException extends Exception {

    public PropertyNotFoundException(BaseProperty property) {
        super("Property of type " + property.getClass().getName() + " cant be set");
    }
}
