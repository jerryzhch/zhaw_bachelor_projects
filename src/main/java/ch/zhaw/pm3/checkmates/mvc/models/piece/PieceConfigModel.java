package ch.zhaw.pm3.checkmates.mvc.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.AttackProperties;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.MovementProperties;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.SkillProperties;
import javafx.beans.property.SimpleObjectProperty;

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
    private final SimpleObjectProperty<PieceType> pieceType;
    private final SimpleObjectProperty<SkillProperties> skills;
    private final MovementProperties movementProperties;
    private final AttackProperties attackProperties;
    private final MovementProperties alternativeFirstMoves;

    public PieceConfigModel(SimpleObjectProperty<PieceType> pieceType, SimpleObjectProperty<SkillProperties> skills,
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
        return pieceType.get();
    }

    /*
     * Setter methods
     * */
    public void setPieceType(PieceType pieceType) {
        this.pieceType.set(pieceType);
    }

    public SkillProperties getSkills() {
        return skills.get();
    }

    public void setSkills(SkillProperties skills) {
        this.skills.set(skills);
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
    public SimpleObjectProperty<PieceType> pieceTypeProperty() {
        return pieceType;
    }

    public SimpleObjectProperty<SkillProperties> skillsProperty() {
        return skills;
    }

    public MovementProperties getAlternativeFirstMoves() {
        return alternativeFirstMoves;
    }
}

