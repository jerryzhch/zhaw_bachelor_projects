package model;

public class ChessPiece {
    private PieceType type;
    private PlayerColor player;

    public ChessPiece(PieceType type, PlayerColor playerColor) {
        this.type = type;
        this.player = playerColor;
    }
}
