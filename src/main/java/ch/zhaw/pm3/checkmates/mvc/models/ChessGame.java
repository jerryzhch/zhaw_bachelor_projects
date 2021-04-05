package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.PiecePlacementModel;

import java.io.IOException;

public class ChessGame {
    private final ChessBoardControl boardController;
    private final GameConfigModel config;

    public ChessGame() throws IOException {
        this.config = new GameConfigModel();
        ChessGameLogic gameLogic = new ChessGameLogic(0, config);
        ChessGameLogicHandler handler = new ChessGameLogicHandler(gameLogic);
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
