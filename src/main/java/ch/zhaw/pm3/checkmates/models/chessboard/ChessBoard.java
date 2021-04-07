package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import ch.zhaw.pm3.checkmates.utils.NotationToPiece;


/**
 * Model of ChessBoard
 *
 * @author nitscman
 */
public class ChessBoard {
    private final int chessBoardSize = 8;
    private final ChessField[][] fields = new ChessField[chessBoardSize][chessBoardSize];
    private PiecePlacement placement = new PiecePlacement();

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoard() {
        createDefaultBoard();
    }

    private void createDefaultBoard() {
        for (int i = 0; i < chessBoardSize; i++) {
            for (int j = 0; j < chessBoardSize; j++) {
                FieldColor fieldColor = (i + j) % 2 == 1 ? FieldColor.Brown : FieldColor.Beige;
                ChessField field = new ChessField(fieldColor, i, j);
                String pieceString = placement.getPiece(i, j);
                if (pieceString != null) {
                    field.setPiece(NotationToPiece.createPieceFromNotation(pieceString, new Skill(false, false, false, false)));
                }
                fields[i][j] = field;
            }
        }
    }

    public ChessField[][] getFields() {
        return fields;
    }

    public PiecePlacement getPlacement() {
        return placement;
    }

    public void setPlacement(PiecePlacement placement) {
        this.placement = placement;
    }

    public int getSize(){
        return chessBoardSize;
    }
}
