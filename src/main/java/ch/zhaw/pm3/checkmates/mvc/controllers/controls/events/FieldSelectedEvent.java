package ch.zhaw.pm3.checkmates.mvc.controllers.controls.events;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessFieldControl;
import javafx.event.Event;
import javafx.event.EventType;

public class FieldSelectedEvent extends Event {

    private final ChessFieldControl field;

    public FieldSelectedEvent(EventType<? extends Event> eventType, ChessFieldControl field) {
        super(eventType);
        this.field = field;
    }

    public ChessFieldControl getField() {
        return field;
    }
}
