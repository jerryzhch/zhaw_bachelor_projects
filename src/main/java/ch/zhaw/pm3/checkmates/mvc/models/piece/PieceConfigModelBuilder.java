package ch.zhaw.pm3.checkmates.mvc.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.PieceTypeNotSetException;
import ch.zhaw.pm3.checkmates.exceptions.PropertyNotFoundException;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.*;
import javafx.beans.property.SimpleObjectProperty;

import java.util.ArrayList;
import java.util.List;


/**
 * Builder for PieceConfigs
 *
 * @author nitscman
 */
public class PieceConfigModelBuilder {
    private PieceType pieceType;
    private SkillProperties skills = new SkillProperties(false, false, false, false);
    private MovementProperties movementProperties = new MovementProperties(new ArrayList<>());
    private AttackProperties attackProperties = new AttackProperties(new ArrayList<>());
    private AlternateFirstMovementProperties alternativeFirstMoves = new AlternateFirstMovementProperties(new ArrayList<>());

    /**
     * Builder for PieceConfig
     */
    public PieceConfigModelBuilder() {

    }

    /**
     * Builder for default PieceConfig
     *
     * @param type The PieceType you need the default of
     */
    public PieceConfigModelBuilder(PieceType type) {
        this.pieceType = type;
        SkillProperties skills = new SkillProperties(false, false, false, false);
        MovementProperties movementProperties = new MovementProperties(new ArrayList<>());
        AttackProperties attackProperties = new AttackProperties(new ArrayList<>());
        AlternateFirstMovementProperties alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());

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
                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(amp);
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

                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());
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

                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());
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

                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());
                break;
            case BISHOP:
                List<DirectionAndRangeProperty> mb = new ArrayList<>();
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(1, -1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 8)));
                mb.add(new DirectionAndRangeProperty(new DirectionProperty(-1, -1), new RangeProperty(1, 8)));
                movementProperties = new MovementProperties(mb);
                attackProperties = new AttackProperties(mb);

                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());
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
                alternativeFirstMoveProperty = new AlternateFirstMovementProperties(new ArrayList<>());
                break;
        }

        this.skills = skills;
        this.movementProperties = movementProperties;
        this.attackProperties = attackProperties;
        this.alternativeFirstMoves = alternativeFirstMoveProperty;
    }

    /**
     * creates empty config builder
     *
     * @return self for chaining
     */
    public PieceConfigModelBuilder createPiece() {
        this.pieceType = pieceType;
        return this;
    }

    /**
     * Adds a Property to a defined Piece
     *
     * @param property
     * @return self for chaining
     * @throws PieceTypeNotSetException  if create Piece has not been called
     * @throws PropertyNotFoundException if Property not Instance of Attack, Movement, AlternateFirstMove or Skill
     */
    public PieceConfigModelBuilder add(BaseProperty property) throws PieceTypeNotSetException, PropertyNotFoundException {
        if (this.pieceType == null) {
            throw new PieceTypeNotSetException();
        }
        if (property instanceof AttackProperties) {
            this.attackProperties = (AttackProperties) property;
            return this;
        }
        if (property instanceof AlternateFirstMovementProperties) {
            this.alternativeFirstMoves = (AlternateFirstMovementProperties) property;
            return this;
        }
        if (property instanceof SkillProperties) {
            this.skills = (SkillProperties) property;
            return this;
        }
        if (property instanceof MovementProperties) {
            this.movementProperties = (MovementProperties) property;
            return this;
        }
        throw new PropertyNotFoundException(property);
    }

    /**
     * @return the PieceConfig that was built
     */
    public PieceConfigModel get() throws PieceTypeNotSetException {
        if (this.pieceType == null) {
            throw new PieceTypeNotSetException();
        }
        return new PieceConfigModel(new SimpleObjectProperty<>(pieceType), new SimpleObjectProperty<>(skills), movementProperties, attackProperties, alternativeFirstMoves);
    }
}
