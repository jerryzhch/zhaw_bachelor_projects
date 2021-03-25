package ch.zhaw.pm3.checkmates.mvc.models;

import javafx.scene.paint.Color;

public class ChessBoard {
    private ChessField[][] board = new ChessField[8][8];

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                //TODO remove later
                //ChessPiece tempPiece = new ChessPiece(PieceType.Type.PAWN, (i + j) % 2 == 0? PlayerColor.WHITE: PlayerColor.BLACK);
                board[i][j] = new ChessField((i + j) % 2 == 0 ? Color.WHITE : Color.BLACK,
                        /*tempPiece, */
                        i, j);
            }
        }
    }

    public ChessBoard(ChessField[][] board) {
        this.board = board;
    }

    /**
     * Creates a standard (8x8, colors[0] & colors[1]) ChessBoard
     *
     * @param colors colors of the fields
     */
    public ChessBoard(Color[] colors) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = new ChessField(colors[(i + j) % 2], i, j);
            }
        }
    }

    public ChessField[][] getBoard() {
        return board;
    }
}
