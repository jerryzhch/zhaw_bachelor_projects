package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.SkillProperties;


/**
 * Model of ChessPiece
 *
 * @author nitscman
 */
public class ChessPieceModel {
    private final PlayerColor player;
    private final PieceType type;
    private final SkillProperties skills;
    private boolean hasMoved;

    public ChessPieceModel(PieceType type, PlayerColor playerColor, SkillProperties skills) {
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
        return skills.canIgnoreCollision();
    }

    public boolean canCastle() {
        return skills.canDoCastling();
    }

    public boolean canCaptureEnPassant() {
        return skills.canDoEnPassant();
    }
}
