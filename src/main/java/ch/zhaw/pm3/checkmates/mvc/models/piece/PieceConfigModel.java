package ch.zhaw.pm3.checkmates.mvc.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.*;
import javafx.beans.property.SimpleObjectProperty;

import java.util.ArrayList;
import java.util.List;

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

    /**
     * default Piece Config by PieceType
     *
     * @param type The PieceType of the Piece
     */
    public PieceConfigModel(PieceType type) {
        this.pieceType = new SimpleObjectProperty<PieceType>(type);
        SkillProperties skills = new SkillProperties(false, false, false, false);
        MovementProperties movementProperties = null;
        AttackProperties attackProperties = null;
        MovementProperties alternativeFirstMoveProperty = null;

        switch (type) {
            case PAWN:
                skills = new SkillProperties(false, false, true, true);
                List<DirectionAndRangeProperty> mp = new ArrayList<>();
                mp.add(new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 1)));
                movementProperties = new MovementProperties(mp);

                List<DirectionAndRangeProperty> ap = new ArrayList<>();
                ap.add(new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 1)));
                ap.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 1)));
                attackProperties = new AttackProperties(ap);

                List<DirectionAndRangeProperty> amp = new ArrayList<>();
                amp.add(new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 2)));
                alternativeFirstMoveProperty = new MovementProperties(amp);
                break;
            case KING:
                skills = new SkillProperties(false, true, false, false);

                List<DirectionAndRangeProperty> mk = new ArrayList<>();
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(0, -1), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(1, 0), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 0), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(1, -1), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 1)));
                mk.add(new DirectionAndRangeProperty(new DirectionProperty(-1, -1), new RangeProperty(1, 1)));
                movementProperties = new MovementProperties(mk);
                attackProperties = new AttackProperties(mk);

                alternativeFirstMoveProperty = new MovementProperties(new ArrayList<>());
                break;
            case QUEEN:
                List<DirectionAndRangeProperty> mq = new ArrayList<>();
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(0, -1), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(1, 0), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 0), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(1, -1), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 8)));
                mq.add(new DirectionAndRangeProperty(new DirectionProperty(-1, -1), new RangeProperty(1, 8)));
                movementProperties = new MovementProperties(mq);
                attackProperties = new AttackProperties(mq);

                alternativeFirstMoveProperty = new MovementProperties(new ArrayList<>());
                break;
            case ROOK:
                skills = new SkillProperties(false, true, false, false);

                List<DirectionAndRangeProperty> mr = new ArrayList<>();
                mr.add(new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 8)));
                mr.add(new DirectionAndRangeProperty(new DirectionProperty(0, -1), new RangeProperty(1, 8)));
                mr.add(new DirectionAndRangeProperty(new DirectionProperty(1, 0), new RangeProperty(1, 8)));
                mr.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 0), new RangeProperty(1, 8)));
                movementProperties = new MovementProperties(mr);
                attackProperties = new AttackProperties(mr);

                alternativeFirstMoveProperty = new MovementProperties(new ArrayList<>());
                break;
            case BISHOP:
                List<DirectionAndRangeProperty> mb = new ArrayList<>();
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(1, -1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(-1, -1), new RangeProperty(1, 8)));
                movementProperties = new MovementProperties(mb);
                attackProperties = new AttackProperties(mb);

                alternativeFirstMoveProperty = new MovementProperties(new ArrayList<>());
                break;
            case KNIGHT:
                List<DirectionAndRangeProperty> mh = new ArrayList<>();
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(1, 2), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 2), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(1, -2), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(-1, -2), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(2, 1), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(2, -1), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(-2, 1), new RangeProperty(1, 1)));
                mh.add(new DirectionAndRangeProperty(new DirectionProperty(-2, -1), new RangeProperty(1, 1)));
                movementProperties = new MovementProperties(mh);
                attackProperties = new AttackProperties(mh);
                alternativeFirstMoveProperty = new MovementProperties(new ArrayList<>());
                break;
        }

        this.skills = new SimpleObjectProperty<>(skills);
        this.movementProperties = movementProperties;
        this.attackProperties = attackProperties;
        this.alternativeFirstMoves = alternativeFirstMoveProperty;
    }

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

