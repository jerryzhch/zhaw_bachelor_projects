package ch.zhaw.pm3.checkmates.models.piece.properties;


/**
 * This class holds properties for skills of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Skill {
    private boolean ignoreCollision;
    private boolean castling;
    private boolean enPassant;
    private boolean isPromotable;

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

    public void setPromotable(Boolean promotable) {
        this.isPromotable = promotable;
    }

    public void setEnPassant(Boolean enPassant) {
        this.enPassant = enPassant;
    }

    public void setCanCastle(Boolean canCastle) {
        this.castling = canCastle;
    }


    public void setIgnoresCollision(Boolean ignoresCollision) {
        this.ignoreCollision = ignoresCollision;
    }
}