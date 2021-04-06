package ch.zhaw.pm3.checkmates.models.piece.properties;


/**
 * This class holds properties for skills of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class SkillProperties {
    private final boolean ignoreCollision;
    private final boolean castling;
    private final boolean enPassant;
    private final boolean canPromote;

    public SkillProperties(Boolean ignoreCollision, Boolean castling, Boolean enPassant, Boolean canPromote) {
        this.ignoreCollision = ignoreCollision;
        this.castling = castling;
        this.enPassant = enPassant;
        this.canPromote = canPromote;
    }

    /*
     * Getter methods
     * */
    public boolean canIgnoreCollision() {
        return ignoreCollision;
    }

    public boolean canDoCastling() {
        return castling;
    }

    public boolean canDoEnPassant() {
        return enPassant;
    }

    public boolean CanPromote() {
        return canPromote;
    }

}