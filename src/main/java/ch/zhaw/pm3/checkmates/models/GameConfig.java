package ch.zhaw.pm3.checkmates.models;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.IllegalPieceColorException;
import ch.zhaw.pm3.checkmates.exceptions.PieceTypeNotSetException;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModelBuilder;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.models.player.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * GameConfigModel implements the Model property for each game configuration created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author agboojer
 */
public class GameConfig {
    private final String configName;
    private final Map<String, Player> players;

    public Map<PieceType, PieceConfigModel> getWhiteConfig() {
        return whiteConfig;
    }

    private Map<PieceType, PieceConfigModel> whiteConfig;
    /**
     * GameConfig Constructor
     */
    public GameConfig() {
        this.configName = "Standard Chess Game";

        Map<String, Player> players = new HashMap<>();
        whiteConfig = new HashMap<>();
        Map<PieceType, PieceConfigModel> blackConfig = new HashMap<>();

        try {
            whiteConfig.put(PieceType.PAWN, new PieceConfigModelBuilder(PieceType.PAWN).get());
            whiteConfig.put(PieceType.ROOK, new PieceConfigModelBuilder(PieceType.ROOK).get());
            whiteConfig.put(PieceType.QUEEN, new PieceConfigModelBuilder(PieceType.QUEEN).get());
            whiteConfig.put(PieceType.KING, new PieceConfigModelBuilder(PieceType.KING).get());
            whiteConfig.put(PieceType.KNIGHT, new PieceConfigModelBuilder(PieceType.KNIGHT).get());
            whiteConfig.put(PieceType.BISHOP, new PieceConfigModelBuilder(PieceType.BISHOP).get());

            blackConfig.put(PieceType.PAWN, new PieceConfigModelBuilder(PieceType.PAWN).get());
            blackConfig.put(PieceType.ROOK, new PieceConfigModelBuilder(PieceType.ROOK).get());
            blackConfig.put(PieceType.QUEEN, new PieceConfigModelBuilder(PieceType.QUEEN).get());
            blackConfig.put(PieceType.KING, new PieceConfigModelBuilder(PieceType.KING).get());
            blackConfig.put(PieceType.KNIGHT, new PieceConfigModelBuilder(PieceType.KNIGHT).get());
            blackConfig.put(PieceType.BISHOP, new PieceConfigModelBuilder(PieceType.BISHOP).get());
        } catch (PieceTypeNotSetException ex) {
            System.out.println("Something went very Wrong");
        }

        Player white = null;
        Player black = null;
        try {
            white = new Player("White", whiteConfig, new PiecePositions("W"));
            black = new Player("Black", blackConfig, new PiecePositions("B"));

            players.put(white.getName(), white);
            players.put(black.getName(), black);
        } catch (IllegalPieceColorException e) {
            e.printStackTrace();
        }

        this.players = players;
    }

    /**
     * GameConfig Constructor
     */
    public GameConfig(String configName, Map<String, Player> players) {
        this.configName = configName;
        this.players = players;
    }

    /**
     * gets the specified player Map
     *
     * @return Map
     */
    public Map<String, Player> getPlayers() {
        return players;
    }

    /**
     * gets the specified Config Name
     *
     * @return config Name
     */
    public String getConfigName() {
        return configName;
    }
}
