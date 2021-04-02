package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModelBuilder;
import ch.zhaw.pm3.checkmates.mvc.models.player.PlayerModel;

import java.util.ArrayList;
import java.util.List;

/**
 * GameConfigModel implements the Model property for each game configuration created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class GameConfigModel {
    private final String configName;
    private final List<PlayerModel> players;

    /**
     * Standard Game Config
     */
    public GameConfigModel() {
        this.configName = "Standard Chess Game";

        List<PlayerModel> players = new ArrayList<>();
        List<PieceConfigModel> whiteConfig = new ArrayList<>();
        List<PieceConfigModel> blackConfig = new ArrayList<>();
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.PAWN).get());
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.ROOK).get());
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.QUEEN).get());
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.KING).get());
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.KNIGHT).get());
        whiteConfig.add(new PieceConfigModelBuilder(PieceType.BISHOP).get());

        blackConfig.add(new PieceConfigModelBuilder(PieceType.PAWN).get());
        blackConfig.add(new PieceConfigModelBuilder(PieceType.ROOK).get());
        blackConfig.add(new PieceConfigModelBuilder(PieceType.QUEEN).get());
        blackConfig.add(new PieceConfigModelBuilder(PieceType.KING).get());
        blackConfig.add(new PieceConfigModelBuilder(PieceType.KNIGHT).get());
        blackConfig.add(new PieceConfigModelBuilder(PieceType.BISHOP).get());

        PlayerModel white = new PlayerModel("White", whiteConfig);
        PlayerModel black = new PlayerModel("Black", blackConfig);

        players.add(white);
        players.add(black);

        this.players = players;
    }

    public GameConfigModel(String configName, List<PlayerModel> players) {
        this.configName = configName;
        this.players = players;
    }

    public List<PlayerModel> getPlayers() {
        return players;
    }

    public String getConfigName() {
        return configName;
    }
}
