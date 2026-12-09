package ch.zhaw.pm3.checkmates.enums;

/**
 * Player Color enum
 * Contains WHITE and BLACK
 *
 * @author acharsaf
 */
public enum PlayerColor {
    WHITE("WHITE"),
    BLACK("BLACK");

    private final String color;

    PlayerColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}
