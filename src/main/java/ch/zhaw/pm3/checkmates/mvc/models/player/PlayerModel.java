package ch.zhaw.pm3.checkmates.mvc.models.player;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.mvc.models.piece.PieceConfigModel;

import java.util.Map;

/**
 * PlayerModel implements the Model property for each player created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class PlayerModel {
    private final String name;
    private final Map<PieceType, PieceConfigModel> pieceConfigs;

    public PlayerModel(String name, Map<PieceType, PieceConfigModel> playerToPieceConfigs) {
        this.name = name;
        this.pieceConfigs = playerToPieceConfigs;
    }

    public String getName() {
        return name;
    }

    public Map<PieceType, PieceConfigModel> getPieceConfigs() {
        return pieceConfigs;
    }

    public PieceConfigModel getPieceConfig(PieceType type) {
        return pieceConfigs.get(type);
    }
}