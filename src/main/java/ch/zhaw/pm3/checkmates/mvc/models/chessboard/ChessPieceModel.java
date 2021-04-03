package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;


public class ChessPieceModel {
    //Player cant change
    private final PlayerColor player;
    private PieceType type;
    //Pawns may transform
    private String image;

    public ChessPieceModel(PieceType type, PlayerColor playerColor) {
        this.type = type;
        this.player = playerColor;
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

}
