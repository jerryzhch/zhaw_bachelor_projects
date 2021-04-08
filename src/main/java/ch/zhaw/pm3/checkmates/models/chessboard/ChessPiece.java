package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;


/**
 * Model of ChessPiece
 *
 * @author nitscman
 */
public class ChessPiece {
    private final PlayerColor player;
    private final PieceType type;
    private final Skill skills;
    private boolean hasMoved;

    public ChessPiece(PieceType type, PlayerColor playerColor, Skill skills) {
        this.type = type;
        this.player = playerColor;
        this.skills = skills;
    }

    public PieceType getType() {
        return type;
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

    public void setHasMoved() {
        hasMoved = true;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public boolean ignoresCollision() {
        return skills.ignoreCollision();
    }

    public boolean canCastle() {
        return skills.canCastle();
    }

    public boolean canCaptureEnPassant() {
        return skills.canCaptureEnPassant();
    }
}
