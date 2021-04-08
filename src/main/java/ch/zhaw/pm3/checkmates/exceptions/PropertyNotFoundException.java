package ch.zhaw.pm3.checkmates.exceptions;

/**
 * An Exception
 * @author nitscman
 */
public class PropertyNotFoundException extends Exception {

    public PropertyNotFoundException(Object property) {
        super("Property of type " + property.getClass().getName() + " cant be set");
    }
}
