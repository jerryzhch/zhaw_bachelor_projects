package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import javafx.scene.paint.Color;

public class ChessBoardModel {
    private ChessFieldModel[][] board = new ChessFieldModel[8][8];

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoardModel() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = new ChessFieldModel((i + j) % 2 == 0 ? Color.WHITE : Color.BLACK, i, j);
            }
        }
    }

    public ChessBoardModel(ChessFieldModel[][] board) {
        this.board = board;
    }

    /**
     * Creates a standard (8x8, colors[0] & colors[1]) ChessBoard
     *
     * @param colors colors of the fields
     */
    public ChessBoardModel(Color[] colors) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = new ChessFieldModel(colors[(i + j) % 2], i, j);
            }
        }
    }

    public ChessFieldModel[][] getBoard() {
        return board;
    }
}
