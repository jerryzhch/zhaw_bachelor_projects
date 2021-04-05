package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;

import java.io.IOException;
import java.util.HashMap;


/**
 * SetupService for a Game of Chess
 *
 * @author nitscman
 */
public class GameSetupService {
    private static final HashMap<Integer, ChessGameService> games = new HashMap<>();

    public static int createNewGame() throws IOException {
        int id = games.size();
        games.put(id, new ChessGameService());
        return id;
    }

    public static int createNewGame(ChessBoardModel b) throws IOException {
        int id = games.size();
        //TODO setup of running game
        games.put(id, new ChessGameService());
        return id;
    }

    public static HashMap<Integer, String> getGameConfigs() {
        return new HashMap<Integer, String>();
    }

    public static ChessBoardControl getGame(int i) {
        return games.get(i).getBoard();
    }
}
