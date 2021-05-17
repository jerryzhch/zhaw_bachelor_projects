package ch.zhaw.pm3.checkmates.models.chessboard;

/**
 * Model of ChessBoard
 *
 * @author nitscman
 */
public class ChessBoard {
    private final int chessBoardSize = 8;
    private final ChessField[][] fields = new ChessField[chessBoardSize][chessBoardSize];

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoard() {
    }

    public ChessField[][] getFields() {
        return fields;
    }

    public int getSize() {
        return chessBoardSize;
    }

}
