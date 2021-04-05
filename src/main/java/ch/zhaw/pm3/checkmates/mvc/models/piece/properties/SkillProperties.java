package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

import javafx.beans.property.SimpleBooleanProperty;

/**
 * This class holds properties for skills of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class SkillProperties extends BaseProperty {
    private final SimpleBooleanProperty ignoreCollision;
    private final SimpleBooleanProperty castling;
    private final SimpleBooleanProperty enPassant;
    private final SimpleBooleanProperty canPromote;

    public SkillProperties(SimpleBooleanProperty ignoreCollision, SimpleBooleanProperty castling, SimpleBooleanProperty enPassant, SimpleBooleanProperty canPromote) {
        this.ignoreCollision = ignoreCollision;
        this.castling = castling;
        this.enPassant = enPassant;
        this.canPromote = canPromote;
    }

    public SkillProperties(Boolean ignoreCollision, Boolean castling, Boolean enPassant, Boolean canPromote) {
        this.ignoreCollision = new SimpleBooleanProperty(ignoreCollision);
        this.castling = new SimpleBooleanProperty(castling);
        this.enPassant = new SimpleBooleanProperty(enPassant);
        this.canPromote = new SimpleBooleanProperty(canPromote);
    }


    /*
     * Getter methods
     * */
    public boolean canIgnoreCollision() {
        return ignoreCollision.get();
    }

    public boolean canDoCastling() {
        return castling.get();
    }

    public boolean canDoEnPassant() {
        return enPassant.get();
    }

    /*
     * Properties
     * */
    public SimpleBooleanProperty ignoreCollisionProperty() {
        return ignoreCollision;
    }


    public SimpleBooleanProperty castlingProperty() {
        return castling;
    }


    public SimpleBooleanProperty enPassantProperty() {
        return enPassant;
    }

    public boolean isCanPromote() {
        return canPromote.get();
    }

    public SimpleBooleanProperty canPromoteProperty() {
        return canPromote;
    }
}