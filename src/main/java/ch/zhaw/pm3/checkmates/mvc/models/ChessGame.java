package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.PiecePlacementModel;

import java.io.IOException;

public class ChessGame {
    private final int playerCount;
    private ChessBoardControl boardController;
    private GameConfigModel config;
    private int turnCount = 0;

    public ChessGame() throws IOException {
        this.config = new GameConfigModel();
        playerCount = this.config.getPlayers().size();

        this.boardController = new ChessBoardControl();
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
