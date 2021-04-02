package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.mvc.models.ChessGame;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;

import java.util.HashMap;

public class GameSetupService {
    private HashMap<Integer, ChessGame> games = new HashMap<>();

    public static HashMap<Integer, String> getGameConfigs() {

        return new HashMap<Integer, String>();
    }


    public int createNewGame() {
        int id = games.size();
        games.put(id, new ChessGame());
        return id;
    }

    public int createNewGame(ChessBoardModel b) {
        int id = games.size();
        games.put(id, new ChessGame());
        return id;
    }

}
