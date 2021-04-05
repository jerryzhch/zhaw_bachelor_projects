package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.PiecePlacementModel;

import java.io.IOException;


/**
 * Represents a single Game between players
 *
 * @author nitscman
 */
public class ChessGameService {
    private final ChessBoardControl boardController;
    private final GameConfigModel config;

    public ChessGameService() throws IOException {
        this.config = new GameConfigModel();
        ChessGameLogic gameLogic = new ChessGameLogic(0, config);
        ChessGameHandler handler = new ChessGameHandler(gameLogic);
        this.boardController = new ChessBoardControl(handler);
    }

    public ChessBoardControl getBoard() {
        return boardController;
    }

    public GameConfigModel getConfig() {
        return config;
    }

    public PiecePlacementModel getPlacement() {
        return boardController.getBoard().getPlacement();
    }
}
