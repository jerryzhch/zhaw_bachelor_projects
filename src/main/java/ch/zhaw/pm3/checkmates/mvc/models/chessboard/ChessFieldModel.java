package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.Optional;


/**
 * Model of ChessField
 *
 * @author nitscman
 */
public class ChessFieldModel extends AnchorPane {

    private final Color color;
    private ChessPieceModel piece;
    private int row;
    private int column;

    public ChessFieldModel(Color color, int row, int column) {
        this.row = row;
        this.column = column;
        this.color = color;
        this.piece = null;
    }

    public ChessFieldModel(Color color, ChessPieceModel piece, int row, int column) {
        this.row = row;
        this.column = column;
        this.piece = piece;
        this.color = color;
    }

    public Optional<ChessPieceModel> getPiece() {
        if (piece != null) {
            return Optional.of(piece);
        }
        return Optional.empty();
    }


    public void setPiece(ChessPieceModel piece) {
        this.piece = piece;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    /**
     * @return Color of Field
     */
    public Color getColor() {
        return color;
    }

}
