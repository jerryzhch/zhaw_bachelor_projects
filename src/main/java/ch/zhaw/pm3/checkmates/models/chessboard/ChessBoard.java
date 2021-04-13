package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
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

    public void createDefaultBoard(PiecePositions[] positions) {
        boolean secondIteration = false;
        for (PiecePositions position : positions) {
            for (int i = 0; i < chessBoardSize; i++) {
                for (int j = 0; j < chessBoardSize; j++) {
                    FieldColor fieldColor = (i + j) % 2 == 1 ? FieldColor.Brown : FieldColor.Beige;
                    ChessField field = new ChessField(fieldColor, i, j);
                    if (!(j > 1)) {
                        String pieceString = position.getPiece(i, j);
                        if (pieceString != null) {
                            field.setPiece(NotationToPiece.createPieceFromNotation(pieceString, new Skill(false, false, false, false)));
                        }
                        assert pieceString != null;
                        if (pieceString.contains("B")) {
                            fields[i][chessBoardSize - 1 - j] = field;
                        } else {
                            fields[i][j] = field;
                        }
                    } else {
                        fields[i][j] = field;
                    }
                }
            }
        }
    }
}
