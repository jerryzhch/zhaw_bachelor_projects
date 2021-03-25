package ch.zhaw.pm3.checkmates.enums;

public class PieceType {

    public enum Type {
        PAWN("Pawn"), //Bauer
        ROOK("Rook"), // turm
        KNIGHT("Knight"), // pferd/springer
        BISHOP("Bishop"), // läufer/ das ding was diagonal läuft
        QUEEN("Queen"), // dame
        KING("King"); // könig

        public final String image;

        private Type(String label) {
            this.image = label;
        }
    }
}