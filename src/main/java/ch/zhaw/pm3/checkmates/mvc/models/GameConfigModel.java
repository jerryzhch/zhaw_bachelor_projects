package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.mvc.models.player.PlayerModel;

import java.util.List;

/**
 * GameConfigModel implements the Model property for each game configuration created in the application within the MVC-Pattern. It receives
 * initial data and stores them into the fields.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class GameConfigModel {
    private final String playerNameCreatingConfig;
    private String passwordHash;
    private final List<PlayerModel> players;

    public GameConfigModel(String playerNameCreatingConfig, String passwordHash, List<PlayerModel> players) {
        this.playerNameCreatingConfig = playerNameCreatingConfig;
        this.passwordHash = passwordHash;
        this.players = players;
    }

    public List<PlayerModel> getPlayers() {
        return players;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getPlayerNameCreatingConfig() {
        return playerNameCreatingConfig;
    }
}
