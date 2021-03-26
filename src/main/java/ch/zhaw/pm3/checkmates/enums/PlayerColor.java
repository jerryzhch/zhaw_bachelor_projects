package ch.zhaw.pm3.checkmates.enums;

public enum PlayerColor {
    BLACK("BLACK"),
    WHITE("WHITE");

    private final String color;

    PlayerColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
}
