package ch.zhaw.pm3.checkmates.models.player;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;

import java.util.Map;

/**
 * PlayerModel implements the Model property for each player created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Player {
    private Map<PieceType, PieceConfigModel> pieceConfigs;
    private PiecePositions startingPositions;
    private String name;

    public Player(String name, Map<PieceType, PieceConfigModel> playerToPieceConfigs, PiecePositions startingPositions) {
        this.name = name;
        this.pieceConfigs = playerToPieceConfigs;
        this.startingPositions = startingPositions;
    }

    /**
     * Returns the playerColor from startingPositions
     *
     * @return the color of the player
     */
    public PlayerColor getColorFromStartPosition() {
        return startingPositions.getColor();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<PieceType, PieceConfigModel> getPieceConfigs() {
        return pieceConfigs;
    }

    public void setPieceConfigs(Map<PieceType, PieceConfigModel> pieceConfigs) {
        this.pieceConfigs = pieceConfigs;
    }

    public PieceConfigModel getPieceConfig(PieceType type) {
        return pieceConfigs.get(type);
    }

    public PiecePositions getStartingPositions() {
        return startingPositions;
    }

    public void setPlayerColor(PlayerColor color) {
        getStartingPositions().setColor(color);
    }

    public void setStartingPosition(PiecePositions startingPositions) {
        this.startingPositions = startingPositions;
    }
}