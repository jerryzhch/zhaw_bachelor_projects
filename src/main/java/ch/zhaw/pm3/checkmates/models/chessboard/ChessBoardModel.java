package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.SkillProperties;
import ch.zhaw.pm3.checkmates.utils.NotationToPiece;


/**
 * Model of ChessBoard
 *
 * @author nitscman
 */
public class ChessBoardModel {
    private final int chessBoardSize = 8;
    private final ChessFieldModel[][] fields = new ChessFieldModel[chessBoardSize][chessBoardSize];
    private PiecePlacementModel placement = new PiecePlacementModel();

    /**
     * Creates a standard (8x8, Black & White) ChessBoard
     */
    public ChessBoardModel() {
        createDefaultBoard();
    }

    private void createDefaultBoard() {
        for (int i = 0; i < chessBoardSize; i++) {
            for (int j = 0; j < chessBoardSize; j++) {
                FieldColor fieldColor = (i + j) % 2 == 1 ? FieldColor.Brown : FieldColor.Beige;
                ChessFieldModel field = new ChessFieldModel(fieldColor, i, j);
                String pieceString = placement.getPiece(i, j);
                if (pieceString != null) {
                    field.setPiece(NotationToPiece.createPieceFromNotation(pieceString, new SkillProperties(false, false, false, false)));
                }
                fields[i][j] = field;
            }
        }
    }

    public ChessFieldModel[][] getFields() {
        return fields;
    }

    public PiecePlacementModel getPlacement() {
        return placement;
    }

    public void setPlacement(PiecePlacementModel placement) {
        this.placement = placement;
    }

    public int getSize(){
        return chessBoardSize;
    }
}
