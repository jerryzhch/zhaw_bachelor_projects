package ch.zhaw.pm3.checkmates.enums;

public enum PieceType {
    PAWN("Pawn"), //Bauer
    ROOK("Rook"), // turm
    KNIGHT("Knight"), // pferd/springer
    BISHOP("Bishop"), // läufer/ das ding was diagonal läuft
    QUEEN("Queen"), // dame
    KING("King"); // könig

    private final String image;

    PieceType(String label) {
        this.image = label;
    }

    public String getImage() {
        return image;
    }
}