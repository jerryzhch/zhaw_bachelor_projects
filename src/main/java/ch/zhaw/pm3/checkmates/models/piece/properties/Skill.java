package ch.zhaw.pm3.checkmates.models.piece.properties;


/**
 * This class holds properties for skills of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Skill {
    private final boolean ignoreCollision;
    private final boolean castling;
    private final boolean enPassant;
    private final boolean isPromotable;

    public Skill(Boolean ignoreCollision, Boolean castling, Boolean enPassant, Boolean isPromotable) {
        this.ignoreCollision = ignoreCollision;
        this.castling = castling;
        this.enPassant = enPassant;
        this.isPromotable = isPromotable;
    }

    /*
     * Getter methods
     * */
    public boolean ignoreCollision() {
        return ignoreCollision;
    }

    public boolean canCastle() {
        return castling;
    }

    public boolean canCaptureEnPassant() {
        return enPassant;
    }

    public boolean isPromotable() {
        return isPromotable;
    }

}