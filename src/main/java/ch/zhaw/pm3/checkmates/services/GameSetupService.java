package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.models.ChessGame;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;

import java.io.IOException;
import java.util.HashMap;

public class GameSetupService {
    private static final HashMap<Integer, ChessGame> games = new HashMap<>();

    public static HashMap<Integer, String> getGameConfigs() {
        return new HashMap<Integer, String>();
    }


    public static int createNewGame() throws IOException {
        int id = games.size();
        games.put(id, new ChessGame());
        return id;
    }

    public static int createNewGame(ChessBoardModel b) throws IOException {
        int id = games.size();
        games.put(id, new ChessGame());
        return id;
    }

    public static ChessBoardControl getGame(int i) {
        return games.get(i).getBoard();
    }
}
