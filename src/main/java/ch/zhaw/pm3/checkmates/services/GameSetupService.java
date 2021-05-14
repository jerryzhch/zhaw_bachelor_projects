package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;

import java.util.HashMap;


/**
 * SetupService for a Game of Chess
 *
 * @author nitscman
 */
public class GameSetupService {
    private static final HashMap<Integer, ChessGameLogic> games = new HashMap<>();

    /**
     * creates a new chessGameLogic and puts its in the internal hashmap
     *
     * @return id the specified key in the hashmap
     */
    public static int createNewGame() {
        //ToDo get the chessBoardModel
        int id = games.size() + 1;
        //TODO setup of running game
        games.put(id, new ChessGameLogic(new GameConfig(), new ChessBoard()));
        return id;
    }


    public static int createGame(GameConfig config, String[] players, PiecePositions[] positions) {
        int id = games.size() + 1;
        games.put(id, new ChessGameLogic(config, players, positions, new ChessBoard()));
        return id;
    }

    /**
     * gets the specified ChessGameLogic by the given index
     *
     * @param index
     * @return ChessGameLogic
     */
    public static ChessGameLogic getGame(int index) {
        return games.get(index);
    }
}
