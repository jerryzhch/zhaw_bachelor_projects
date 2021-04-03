package ch.zhaw.pm3.checkmates.mvc.models.piece.properties;

import javafx.beans.property.SimpleBooleanProperty;

/**
 * This class holds properties for skills of a chess piece
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class SkillProperties {
    private final SimpleBooleanProperty ignoreCollision;
    private final SimpleBooleanProperty castling;
    private final SimpleBooleanProperty enPassant;

    public SkillProperties(SimpleBooleanProperty ignoreCollision, SimpleBooleanProperty castling, SimpleBooleanProperty enPassant) {
        this.ignoreCollision = ignoreCollision;
        this.castling = castling;
        this.enPassant = enPassant;
    }

    /*
     * Getter methods
     * */
    public boolean doesIgnoreCollision() {
        return ignoreCollision.get();
    }

    public boolean doesCastling() {
        return castling.get();
    }

    public boolean doesEnPassant() {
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
}