package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;


public class ChessPieceModel {
    private final PlayerColor player;
    PieceType type;
    //Pawns may transform
    private String image;
    private boolean hasMoved;

    public ChessPieceModel(PieceType type, PlayerColor playerColor) {
        this.type = type;
        this.player = playerColor;
        this.hasMoved = false;
    }

    public PieceType getType() {
        return type;
    }

    public void setType(PieceType type) {
        this.type = type;
    }

    public String getImage() {
        return type.getImage();
    }

    public PlayerColor getPlayer() {
        return player;
    }

    public boolean getHasMoved() {
        return hasMoved;
    }

    public void hasMoved() {
        hasMoved = true;
    }
}
