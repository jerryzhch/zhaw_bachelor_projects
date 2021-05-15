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
    private  PieceType type;
    private  Skill skills;
    private boolean hasMoved;

    public ChessPiece(PieceType type, PlayerColor playerColor, Skill skills) {
        this.type = type;
        this.player = playerColor;
        this.skills = skills;
    }

    public PieceType getType() {
        return type;
    }

    public PlayerColor getPlayer() {
        return player;
    }

    public void setType(PieceType type) {
        this.type = type;
    }

    public void setSkills(Skill skills) {
        this.skills = skills;
    }

    public void setHasMoved() {
        hasMoved = true;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public Skill getSkills() {
        return skills;
    }

    public boolean ignoresCollision() {
        return skills.ignoreCollision();
    }
}
