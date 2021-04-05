package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModelBuilder;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceTypeNotSetException;
import ch.zhaw.pm3.checkmates.mvc.models.player.PlayerModel;

import java.util.HashMap;
import java.util.Map;

/**
 * GameConfigModel implements the Model property for each game configuration created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class GameConfigModel {
    private final String configName;
    private final Map<String, PlayerModel> players;

    /**
     * Standard Game Config
     */
    public GameConfigModel() {
        this.configName = "Standard Chess Game";

        Map<String, PlayerModel> players = new HashMap<>();
        Map<PieceType, PieceConfigModel> whiteConfig = new HashMap<>();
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
            System.out.println("Something is very Wrong");
        }

        PlayerModel white = new PlayerModel("White", whiteConfig);
        PlayerModel black = new PlayerModel("Black", blackConfig);

        players.put(white.getName(), white);
        players.put(black.getName(), black);

        this.players = players;
    }

    public GameConfigModel(String configName, Map<String, PlayerModel> players) {
        this.configName = configName;
        this.players = players;
    }

    public Map<String, PlayerModel> getPlayers() {
        return players;
    }

    public String getConfigName() {
        return configName;
    }
}
