package ch.zhaw.pm3.checkmates.mvc.models.piece;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.properties.*;
import javafx.beans.property.SimpleObjectProperty;

import java.util.ArrayList;
import java.util.List;

public class PieceConfigModelBuilder {
    private final SkillProperties skills;
    private final MovementProperties movementProperties;
    private final AttackProperties attackProperties;
    private final MovementProperties alternativeFirstMoves;
    PieceType pieceType;

    public PieceConfigModelBuilder(PieceType type) {
        this.pieceType = type;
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

        this.skills = skills;
        this.movementProperties = movementProperties;
        this.attackProperties = attackProperties;
        this.alternativeFirstMoves = alternativeFirstMoveProperty;

    }

    public PieceConfigModel get() {
        return new PieceConfigModel(new SimpleObjectProperty<>(pieceType), new SimpleObjectProperty<>(skills), movementProperties, attackProperties, alternativeFirstMoves);
    }
}
