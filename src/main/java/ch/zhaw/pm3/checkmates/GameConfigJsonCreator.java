package ch.zhaw.pm3.checkmates;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.piece.properties.*;
import ch.zhaw.pm3.checkmates.models.player.Player;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * GameConfigJsonCreator Class provides a main method to create json files outside the main application.
 * For dev use only; will not be included into the release (master) branch.
 *
 * @author agboojer
 */
public class GameConfigJsonCreator {

    /**
     * the main class for creating a demo json
     *
     * @param args the command line args
     */
    public static void main(String[] args) {
        try {
            DirectionAndRange d1 = new DirectionAndRange(new Direction(1, 1), new Range(1, 1));
            DirectionAndRange d2 = new DirectionAndRange(new Direction(0, 1), new Range(1, 1));
            DirectionAndRange d3 = new DirectionAndRange(new Direction(-1, 1), new Range(1, 1));
            DirectionAndRange d4 = new DirectionAndRange(new Direction(-1, 0), new Range(1, 1));
            DirectionAndRange d5 = new DirectionAndRange(new Direction(-1, -1), new Range(1, 1));
            DirectionAndRange d6 = new DirectionAndRange(new Direction(0, -1), new Range(1, 1));
            DirectionAndRange d7 = new DirectionAndRange(new Direction(1, -1), new Range(1, 1));
            DirectionAndRange d8 = new DirectionAndRange(new Direction(1, 0), new Range(1, 1));
            DirectionAndRange dPawnFirstMove = new DirectionAndRange(new Direction(0, 2), new Range(1, 1));
            List<DirectionAndRange> directionAndRange;
            directionAndRange = new ArrayList<>() {{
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
                    new Movement(directionAndRange), new Attack(directionAndRange),
                    null
            );
            PieceConfigModel pieceConfigModel2 = new PieceConfigModel(PieceType.PAWN,
                    new Skill(false, false, true, true),
                    new Movement(directionAndRange),
                    new Attack(directionAndRange),
                    new Movement(new ArrayList<>() {
                        {
                            add(dPawnFirstMove);
                        }
                    })
            );
            Player p1 = new Player("Jack", new HashMap<>() {{
                put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
                put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
            }}, new PiecePositions("W"));


            Player p2 = new Player("Mike", new HashMap<>() {{
                put(pieceConfigModel1.getPieceType(), pieceConfigModel1);
                put(pieceConfigModel2.getPieceType(), pieceConfigModel2);
            }}, new PiecePositions("B"));


            Map<String, Player> player = new HashMap<>() {{
                put(p1.getName(), p1);
                put(p2.getName(), p2);
            }};


            GameConfig gameConfig = new GameConfig("example", player);

            ConfigFileService.defaultInitialize();

            ConfigFileService.saveGameConfig(gameConfig.getConfigName(), gameConfig);

            Map<String, GameConfig> g = ConfigFileService.getGameConfigs();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
