package ch.zhaw.pm3.checkmates.services.res;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.properties.*;
import ch.zhaw.pm3.checkmates.models.player.PlayerModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameModelDouble {
    private final GameConfigModel gameConfigModel;

    public GameModelDouble() {
        DirectionAndRangeProperty d1 = new DirectionAndRangeProperty(new DirectionProperty(1, 1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d2 = new DirectionAndRangeProperty(new DirectionProperty(0, 1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d3 = new DirectionAndRangeProperty(new DirectionProperty(-1, 1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d4 = new DirectionAndRangeProperty(new DirectionProperty(-1, 0), new RangeProperty(1, 1));
        DirectionAndRangeProperty d5 = new DirectionAndRangeProperty(new DirectionProperty(-1, -1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d6 = new DirectionAndRangeProperty(new DirectionProperty(0, -1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d7 = new DirectionAndRangeProperty(new DirectionProperty(1, -1), new RangeProperty(1, 1));
        DirectionAndRangeProperty d8 = new DirectionAndRangeProperty(new DirectionProperty(1, 0), new RangeProperty(1, 1));
        DirectionAndRangeProperty dPawnFirstMove = new DirectionAndRangeProperty(new DirectionProperty(0, 2), new RangeProperty(1, 1));
        List<DirectionAndRangeProperty> directionAndRange = new ArrayList<>() {{
            add(d1);
            add(d2);
            add(d3);
            add(d4);
            add(d5);
            add(d6);
            add(d7);
            add(d8);
        }};
        PieceConfigModel pieceConfigModel1 = new PieceConfigModel(
                PieceType.KING,
                new SkillProperties(false, true, false, false),
                new MovementProperties(directionAndRange), new AttackProperties(directionAndRange),
                null
        );
        PieceConfigModel pieceConfigModel2 = new PieceConfigModel(PieceType.PAWN,
                new SkillProperties(false, false, true, true),
                new MovementProperties(directionAndRange),
                new AttackProperties(directionAndRange),
                new MovementProperties(new ArrayList<>() {
                    {
                        add(dPawnFirstMove);
                    }
                })
        );
        PlayerModel p1 = new PlayerModel("Jack", new HashMap<>() {{
            put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
            put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
        }});

        PlayerModel p2 = new PlayerModel("Mike", new HashMap<>() {{
            put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
            put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
        }});

        Map<String, PlayerModel> player = new HashMap<>() {{
            put(p1.getName(), p1);
            put(p2.getName(), p2);
        }};
        gameConfigModel = new GameConfigModel("gameMockConfig", player);
    }

    public GameConfigModel getGameModelDouble() {
        return gameConfigModel;
    }
}
