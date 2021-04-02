package ch.zhaw.pm3.checkmates.mvc.models;

import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.PiecePlacementModel;

public class ChessGame {
    private ChessBoardModel board;
    private GameConfigModel config;

    public ChessGame() {
        this.board = new ChessBoardModel();
    }

    public ChessGame(ChessBoardModel board, GameConfigModel config) {
        this.board = board;
        this.config = config;
    }

    public ChessBoardModel getBoard() {
        return board;
    }

    public void setBoard(ChessBoardModel board) {
        this.board = board;
    }

    public GameConfigModel getConfig() {
        return config;
    }

    public void setConfig(GameConfigModel config) {
        this.config = config;
    }

    public PiecePlacementModel getPlacement() {
        return board.getPlacement();
    }

    public void setPlacement(PiecePlacementModel placement) {
        this.board.setPlacement(placement);
    }
}
