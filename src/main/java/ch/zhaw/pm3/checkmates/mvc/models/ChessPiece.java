package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;

import static ch.zhaw.pm3.checkmates.enums.PieceType.Type;

public class ChessPiece {
    //Player cant change
    private final PlayerColor player;
    //Pawns may transform
    private String image;
    private Type type;

    public ChessPiece(Type type, PlayerColor playerColor) {
        this.type = type;
        this.player = playerColor;
        setImage();
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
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
        this.image = type.image + "_" + PlayerColor.BLACK + ".png";
    }
}
