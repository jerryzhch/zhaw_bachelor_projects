package ch.zhaw.pm3.checkmates.enums;

import javafx.scene.paint.Color;

/**
 * Field Color enum for the chess fields.
 * Contains brown and beige
 *
 * @author acharsaf
 */
public enum FieldColor {
    BLACK(Color.BROWN),
    WHITE(Color.GRAY);

    private final Color color;

    FieldColor(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}