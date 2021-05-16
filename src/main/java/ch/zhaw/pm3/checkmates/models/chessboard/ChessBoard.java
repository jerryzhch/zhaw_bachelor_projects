package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.exceptions.UnequalBoardsException;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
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
    private PiecePlacement placement;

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

    public void setField(ChessField field, int collum, int row) {
        fields[collum][row] = field;
    }

    public void setPlacement(PiecePlacement placement) {
        this.placement = placement;
    }

    public void createDefaultBoard(PiecePositions[] positions) {
        try {
            positions[0].setColor(PlayerColor.WHITE);
            positions[1].setColor(PlayerColor.BLACK);
            placement = new PiecePlacement(positions[1].getPiecePositions(), positions[0].getPiecePositions());
        } catch (UnequalBoardsException e) {
            e.printStackTrace();
        }
        for (int i = 0; i < chessBoardSize; i++) {
            for (int j = 0; j < chessBoardSize; j++) {
                FieldColor fieldColor = (i + j) % 2 == 1 ? FieldColor.Brown : FieldColor.Beige;
                ChessField field = new ChessField(fieldColor, i, j);
                String pieceString = placement.getPiece(i, j);
                if (pieceString != null) {
                    field.setPiece(NotationToPiece.createPieceFromNotation(pieceString, new Skill(false, false, false, false)));
                }
            }
        }
    }
}
