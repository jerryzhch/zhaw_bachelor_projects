package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.models.piece.properties.AttackProperties;
import ch.zhaw.pm3.checkmates.models.piece.properties.MovementProperties;
import ch.zhaw.pm3.checkmates.models.piece.properties.SkillProperties;

/**
 * PieceConfigModel implements the Model property for each piece created in the application within the MVC-Pattern. It receives
 * initial data and data from the Controller, stores them into the fields and notifies the Controller
 * through the bind methods, if updates to the View are necessary.
 * <p>
 * It uses a handful proprietary properties defined, created and stored a separate package
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class PieceConfigModel {
    private PieceType pieceType;
    private SkillProperties skills;
    private final MovementProperties movementProperties;
    private final AttackProperties attackProperties;
    private final MovementProperties alternativeFirstMoves;

    public PieceConfigModel(PieceType pieceType, SkillProperties skills,
                            MovementProperties movementProperties, AttackProperties attackProperties, MovementProperties alternativeFirstMoves) {
        this.pieceType = pieceType;
        this.skills = skills;
        this.movementProperties = movementProperties;
        this.attackProperties = attackProperties;
        this.alternativeFirstMoves = alternativeFirstMoves;
    }

    private void setProperties(SkillProperties skills, MovementProperties movementProperties, AttackProperties attackProperties, MovementProperties alternativeFirstMove) {

    }

    /*
     * Getter methods
     * */
    public PieceType getPieceType() {
        return pieceType;
    }

    /*
     * Setter methods
     * */
    public void setPieceType(PieceType pieceType) {
        this.pieceType = pieceType;
    }

    public SkillProperties getSkills() {
        return skills;
    }

    public void setSkills(SkillProperties skills) {
        this.skills = skills;
    }

    public MovementProperties getMovementProperties() {
        return movementProperties;
    }

    public AttackProperties getAttackProperties() {
        return attackProperties;
    }

    /*
     * Properties
     * */
    public PieceType pieceTypeProperty() {
        return pieceType;
    }

    public SkillProperties skillsProperty() {
        return skills;
    }

    public MovementProperties getAlternativeFirstMoves() {
        return alternativeFirstMoves;
    }

    public boolean IgnoresCollision() {
        return skills.canIgnoreCollision();
    }
}

