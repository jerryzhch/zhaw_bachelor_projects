package ch.zhaw.pm3.checkmates.mvc.models.piece;

import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.BaseProperty;

public class PropertyNotFoundException extends Exception {

    public PropertyNotFoundException(BaseProperty property) {
        super("Property of type " + property.getClass().getName() + " cant be set");
    }
}
