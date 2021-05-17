package ch.zhaw.pm3.checkmates.services.res;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.IllegalPieceColorException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.piece.properties.Direction;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.models.piece.properties.Range;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import ch.zhaw.pm3.checkmates.models.player.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameModelDouble {
    private final GameConfig gameConfig;

    public GameModelDouble() {
        DirectionAndRange d1 = new DirectionAndRange(new Direction(1, 1), new Range(1, 1));
        DirectionAndRange d2 = new DirectionAndRange(new Direction(0, 1), new Range(1, 1));
        DirectionAndRange d3 = new DirectionAndRange(new Direction(-1, 1), new Range(1, 1));
        DirectionAndRange d4 = new DirectionAndRange(new Direction(-1, 0), new Range(1, 1));
        DirectionAndRange d5 = new DirectionAndRange(new Direction(-1, -1), new Range(1, 1));
        DirectionAndRange d6 = new DirectionAndRange(new Direction(0, -1), new Range(1, 1));
        DirectionAndRange d7 = new DirectionAndRange(new Direction(1, -1), new Range(1, 1));
        DirectionAndRange d8 = new DirectionAndRange(new Direction(1, 0), new Range(1, 1));
        DirectionAndRange dPawnFirstMove = new DirectionAndRange(new Direction(0, 2), new Range(1, 1));
        List<DirectionAndRange> directionAndRange = new ArrayList<>() {{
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
                new Skill(false, true, false, false),
                directionAndRange, directionAndRange,
                null
        );
        PieceConfigModel pieceConfigModel2 = new PieceConfigModel(PieceType.PAWN,
                new Skill(false, false, true, true),
                directionAndRange,
                directionAndRange,
                new ArrayList<>() {
                    {
                        add(dPawnFirstMove);
                    }
                }
        );
        Player p1 = null;
        Player p2 = null;
        try {
            p1 = new Player("Jack", new HashMap<>() {{
                put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
                put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
            }}, new PiecePositions("W"));
            p2 = new Player("Mike", new HashMap<>() {{
                put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
                put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
            }}, new PiecePositions("B"));
        } catch (IllegalPieceColorException e) {
            e.printStackTrace();
        }

        Player finalP = p1;
        Player finalP1 = p2;
        Map<String, Player> player = new HashMap<>() {{
            put(finalP.getName(), finalP);
            put(finalP1.getName(), finalP1);
        }};
        gameConfig = new GameConfig("gameMockConfig", player);
    }

    public GameConfig getGameModelDouble() {
        return gameConfig;
    }
}
