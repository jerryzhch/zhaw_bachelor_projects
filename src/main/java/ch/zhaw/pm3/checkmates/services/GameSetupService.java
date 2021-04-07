package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;

import java.io.IOException;
import java.util.HashMap;


/**
 * SetupService for a Game of Chess
 *
 * @author nitscman
 */
public class GameSetupService {
    private static final HashMap<Integer, ChessGameLogic> games = new HashMap<>();

    public static int createNewGame() throws IOException {
        //ToDo get the chessBoardModel
        int id = games.size() + 1;
        //TODO setup of running game
        games.put(id, new ChessGameLogic(new GameConfig(),new ChessBoard()));
        return id;
    }

    public static HashMap<Integer, String> getGameConfigs() {
        return new HashMap<Integer, String>();
    }

    public static ChessGameLogic getGame(int i) {
        return games.get(i);
    }
}
