package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import ch.zhaw.pm3.checkmates.utils.NotationToPiece;
import javafx.scene.paint.Color;


/**
 * Model of ChessBoard
 *
 * @author nitscman
 */
public class ChessBoardModel {
    private ChessFieldModel[][] board = new ChessFieldModel[8][8];
    private PiecePlacementModel placement = new PiecePlacementModel();

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoardModel() {
        createDefaultBoard(new Color[]{Color.WHITE, Color.BLACK});
    }

    /**
     * creates a board by board on placment
     *
     * @param board     the Model with Fields
     * @param placement the placement of pieces
     */
    public ChessBoardModel(ChessFieldModel[][] board, PiecePlacementModel placement) {
        this.board = board;
        this.placement = placement;
    }

    /**
     * Creates a standard (8x8, colors[0] & colors[1]) ChessBoard
     *
     * @param colors colors of the fields
     */
    public ChessBoardModel(Color[] colors) {
        createDefaultBoard(colors);
    }

    private void createDefaultBoard(Color[] colors) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                ChessFieldModel field = new ChessFieldModel(colors[(i + j) % 2], i, j);
                String pieceString = placement.getPiece(i, j);
                if (pieceString != null) {
                    field.setPiece(NotationToPiece.createPieceFromNotation(pieceString));
                }

                board[i][j] = field;
            }
        }
    }

    public ChessFieldModel[][] getBoard() {
        return board;
    }

    public PiecePlacementModel getPlacement() {
        return placement;
    }

    public void setPlacement(PiecePlacementModel placement) {
        this.placement = placement;
    }
}
