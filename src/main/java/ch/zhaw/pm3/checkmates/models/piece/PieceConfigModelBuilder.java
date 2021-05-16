package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.DirectionAndRangeType;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.PieceTypeNotSetException;
import ch.zhaw.pm3.checkmates.exceptions.PropertyNotFoundException;
import ch.zhaw.pm3.checkmates.models.piece.properties.Direction;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.piece.properties.Range;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;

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
    private List<DirectionAndRange> movement;
    private List<DirectionAndRange> attack;
    private List<DirectionAndRange> alternativeFirstMoves;

    /**
     * Builder for default PieceConfig
     *
     * @param type The PieceType you need the default of
     */
    public PieceConfigModelBuilder(PieceType type) {
        this.pieceType = type;
        Skill skills = new Skill(false, false, false, false);
        List<DirectionAndRange> movement = new ArrayList<>();
        List<DirectionAndRange> attack = new ArrayList<>();
        List<DirectionAndRange> alternativeFirstMoveProperty = new ArrayList<>();

        switch (type) {
            case PAWN:
                skills = new Skill(false, false, true, true);
                movement.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 1)));


                attack.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 1)));
                attack.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 1)));

                alternativeFirstMoveProperty.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 2)));
                break;
            case KING:
                skills = new Skill(false, true, false, false);

                movement.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 1)));
                attack.addAll(movement);
                break;
            case QUEEN:
                movement.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 8)));
                attack.addAll(movement);
                break;
            case ROOK:
                skills = new Skill(false, true, false, false);
                movement.add(new DirectionAndRange(new Direction(0, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(0, -1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(1, 0), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, 0), new Range(1, 8)));
                attack.addAll(movement);
                break;
            case BISHOP:
                movement.add(new DirectionAndRange(new Direction(1, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(1, -1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, 1), new Range(1, 8)));
                movement.add(new DirectionAndRange(new Direction(-1, -1), new Range(1, 8)));
                attack.addAll(movement);
                break;
            case KNIGHT:
                movement.add(new DirectionAndRange(new Direction(1, 2), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-1, 2), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(1, -2), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-1, -2), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(2, 1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(2, -1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-2, 1), new Range(1, 1)));
                movement.add(new DirectionAndRange(new Direction(-2, -1), new Range(1, 1)));
                attack.addAll(movement);
                break;
        }

        this.skills = skills;
        this.movement = movement;
        this.attack = attack;
        this.alternativeFirstMoves = alternativeFirstMoveProperty;
    }


    /**
     * Adds a Property to a defined Piece
     *
     * @param data the data to be saved
     * @return self for chaining
     * @throws PieceTypeNotSetException  if create Piece has not been called
     * @throws PropertyNotFoundException if Property not Instance of Attack, Movement, AlternateFirstMove or Skill
     */
    public PieceConfigModelBuilder add(Object data, String type) throws PieceTypeNotSetException, PropertyNotFoundException {
        if (this.pieceType == null) {
            throw new PieceTypeNotSetException();
        }
        if (type.equals(DirectionAndRangeType.Attack.getType())) {
            this.attack = (List<DirectionAndRange>) (data);
            return this;
        }
        if (type.equals(DirectionAndRangeType.AlternateFirstMovement.getType())) {
            this.alternativeFirstMoves = (List<DirectionAndRange>) (data);
            return this;
        }
        if (data instanceof Skill) {
            this.skills = (Skill) data;
            return this;
        }
        if (type.equals(DirectionAndRangeType.Movement.getType())) {
            this.movement = (List<DirectionAndRange>) (data);
            return this;
        }
        throw new PropertyNotFoundException(data);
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
