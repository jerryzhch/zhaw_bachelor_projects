package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.PieceTypeNotSetException;
import ch.zhaw.pm3.checkmates.exceptions.PropertyNotFoundException;
import ch.zhaw.pm3.checkmates.models.piece.properties.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Builder for PieceConfigs
 *
 * @author nitscman
 */
public class PieceConfigModelBuilder {
    private PieceType pieceType;
    private Skill skills = new Skill(false, false, false, false);
    private Movement movement = new Movement(new ArrayList<>());
    private Attack attack = new Attack(new ArrayList<>());
    private AlternateFirstMovement alternativeFirstMoves = new AlternateFirstMovement(new ArrayList<>());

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
        Skill skills = new Skill(false, false, false, false);
        Movement movement = new Movement(new ArrayList<>());
        Attack attack = new Attack(new ArrayList<>());
        AlternateFirstMovement alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());

        switch (type) {
            case PAWN:
                skills = new Skill(false, false, true, true);
                List<DirectionAndRange> mp = new ArrayList<>();
                mp.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 1)));
                movement = new Movement(mp);

                List<DirectionAndRange> ap = new ArrayList<>();
                ap.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 1)));
                ap.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 1)));
                attack = new Attack(ap);

                List<DirectionAndRange> amp = new ArrayList<>();
                amp.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 2)));
                alternativeFirstMoveProperty = new AlternateFirstMovement(amp);
                break;
            case KING:
                skills = new Skill(false, true, false, false);

                List<DirectionAndRange> mk = new ArrayList<>();
                mk.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 1)));
                mk.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 1)));
                movement = new Movement(mk);
                attack = new Attack(mk);

                alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());
                break;
            case QUEEN:
                List<DirectionAndRange> mq = new ArrayList<>();
                mq.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 8)));
                mq.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 8)));
                movement = new Movement(mq);
                attack = new Attack(mq);

                alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());
                break;
            case ROOK:
                skills = new Skill(false, true, false, false);

                List<DirectionAndRange> mr = new ArrayList<>();
                mr.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 8)));
                mr.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 8)));
                mr.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 8)));
                mr.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 8)));
                movement = new Movement(mr);
                attack = new Attack(mr);

                alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());
                break;
            case BISHOP:
                List<DirectionAndRange> mb = new ArrayList<>();
                mb.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 8)));
                mb.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 8)));
                mb.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 8)));
                mb.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 8)));
                movement = new Movement(mb);
                attack = new Attack(mb);

                alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());
                break;
            case KNIGHT:
                List<DirectionAndRange> mh = new ArrayList<>();
                mh.add(new DirectionAndRange(new Direction(1, 2), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(-1, 2), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(1, -2), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(-1, -2), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(2, 1), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(2, -1), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(-2, 1), new Range(1, 1)));
                mh.add(new DirectionAndRange(new Direction(-2, -1), new Range(1, 1)));
                movement = new Movement(mh);
                attack = new Attack(mh);
                alternativeFirstMoveProperty = new AlternateFirstMovement(new ArrayList<>());
                break;
        }

        this.skills = skills;
        this.movement = movement;
        this.attack = attack;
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
    public PieceConfigModelBuilder add(Object property) throws PieceTypeNotSetException, PropertyNotFoundException {
        if (this.pieceType == null) {
            throw new PieceTypeNotSetException();
        }
        if (property instanceof Attack) {
            this.attack = (Attack) property;
            return this;
        }
        if (property instanceof AlternateFirstMovement) {
            this.alternativeFirstMoves = (AlternateFirstMovement) property;
            return this;
        }
        if (property instanceof Skill) {
            this.skills = (Skill) property;
            return this;
        }
        if (property instanceof Movement) {
            this.movement = (Movement) property;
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
        return new PieceConfigModel(pieceType, skills, movement, attack, alternativeFirstMoves);
    }
}
