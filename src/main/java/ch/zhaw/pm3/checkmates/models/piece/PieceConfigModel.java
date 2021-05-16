package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;

import java.util.ArrayList;
import java.util.List;

/**
 * PieceConfigModel implements the Model property for each piece created in the application within the MVC-Pattern. It receives
 * initial data and data from the Controller, stores them into the fields and notifies the Controller
 * through the bind methods, if updates to the View are necessary.
 * <p>
 * It uses a handful proprietary properties defined, created and stored a separate package
 *
 * @author agboojer
 */
public class PieceConfigModel {
    private PieceType pieceType;
    private Skill skills;
    private final List<DirectionAndRange> movements;
    private final List<DirectionAndRange> attacks;
    private final List<DirectionAndRange> alternativeFirstMoves;
    private String pieceName;

    /**
     * @param pieceType             the specified PieceType for the piece
     * @param skills                the specified properties option for the pieces
     * @param movement              the specified movement option for the pieces
     * @param attack                the specified attack movement option for the pieces
     * @param alternativeFirstMoves the specified alternative move on the first turn for the pieces
     */
    public PieceConfigModel(PieceType pieceType, Skill skills,
                            List<DirectionAndRange> movement, List<DirectionAndRange> attack, List<DirectionAndRange> alternativeFirstMoves) {
        this.pieceType = pieceType;
        this.pieceName = pieceType.name();
        this.skills = skills;
        this.movements = movement;
        this.attacks = attack;
        this.alternativeFirstMoves = alternativeFirstMoves;
    }

    /*
     * Getter methods
     * */
    public PieceType getPieceType() {
        return pieceType;
    }

    public List<DirectionAndRange> getMovementProperties() {
        if (movements != null) {
            return movements;
        } else {
            return new ArrayList<>();
        }
    }

    public List<DirectionAndRange> getAttackProperties() {
        if (attacks != null) {
            return attacks;
        } else {
            return new ArrayList<>();
        }
    }

    public List<DirectionAndRange> getAlternativeFirstMoves() {
        if (alternativeFirstMoves != null) {
            return alternativeFirstMoves;
        } else {
            return new ArrayList<>();
        }
    }

    public Skill getSkills() {
        return skills;
    }

    public String getPieceName() {
        return pieceName;
    }
}

