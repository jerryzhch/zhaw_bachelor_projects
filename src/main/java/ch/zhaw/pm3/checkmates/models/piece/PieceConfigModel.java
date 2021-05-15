package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.models.piece.properties.Attack;
import ch.zhaw.pm3.checkmates.models.piece.properties.Movement;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;

import java.util.ArrayList;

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
    private final Movement movement;
    private final Attack attack;
    private final Movement alternativeFirstMoves;
    private String pieceName;

    /**
     * @param pieceType             the specified PieceType for the piece
     * @param skills                the specified properties option for the pieces
     * @param movement              the specified movement option for the pieces
     * @param attack                the specified attack movement option for the pieces
     * @param alternativeFirstMoves the specified alternative move on the first turn for the pieces
     */
    public PieceConfigModel(PieceType pieceType, Skill skills,
                            Movement movement, Attack attack, Movement alternativeFirstMoves) {
        this.pieceType = pieceType;
        this.pieceName = pieceType.name();
        this.skills = skills;
        this.movement = movement;
        this.attack = attack;
        this.alternativeFirstMoves = alternativeFirstMoves;
    }

    /*
     * Getter methods
     * */
    public PieceType getPieceType() {
        return pieceType;
    }

    public Movement getMovementProperties() {
        if (movement != null) {
            return movement;
        } else {
            return new Movement(new ArrayList<>());
        }
    }

    public Attack getAttackProperties() {
        if (attack != null) {
            return attack;
        } else {
            return new Attack(new ArrayList<>());
        }
    }

    public Movement getAlternativeFirstMoves() {
        if (alternativeFirstMoves != null) {
            return alternativeFirstMoves;
        } else {
            return new Movement(new ArrayList<>());
        }
    }

    public Skill getSkills() {
        return skills;
    }

    public String getPieceName() {
        return pieceName;
    }
}

