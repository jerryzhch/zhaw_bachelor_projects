package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;


public class ChessPiece {
    //Player cant change
    private final PlayerColor player;
    //Pawns may transform
    private String image;
    PieceType type;

    public ChessPiece(PieceType type, PlayerColor playerColor) {
        this.type = type;
        this.player = playerColor;
        setImage();
    }

    public PieceType getType() {
        return type;
    }

    public void setType(PieceType type) {
        this.type = type;
        setImage();
    }

    public String getImage() {
        return image;
    }

    public PlayerColor getPlayer() {
        return player;
    }

    public void setImage() {
        this.image = type.getImage() + "_" + PlayerColor.BLACK + ".png";
    }
}
