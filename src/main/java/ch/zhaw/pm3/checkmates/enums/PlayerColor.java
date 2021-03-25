package ch.zhaw.pm3.checkmates.enums;

public enum PlayerColor {
    BLACK("BLACK"),
    WHITE("WHITE");

    private final String color;

    public String getColor() {
        return color;
    }

    private PlayerColor(String color) {
        this.color = color;
    }
}
