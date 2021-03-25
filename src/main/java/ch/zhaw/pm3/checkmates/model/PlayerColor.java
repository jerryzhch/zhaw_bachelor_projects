package ch.zhaw.pm3.checkmates.model;

public enum PlayerColor {
    BLACK("BLACK"),
    WHITE("WHITE");

    public final String label;

    private PlayerColor(String label) {
        this.label = label;
    }
}
