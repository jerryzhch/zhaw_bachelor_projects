package ch.zhaw.pm3.checkmates.models.chessboard;


import ch.zhaw.pm3.checkmates.enums.FieldColor;


/**
 * Model of ChessField
 *
 * @author nitscman
 */
public class ChessField {
    private final FieldColor fieldColor;
    private final int column;
    private final int row;
    private ChessPiece piece;

    /**
     * creates new chess field with dedicated field color and column and row coordinates
     *
     * @param fieldColor fieldColor
     * @param column     y-axis
     * @param row        x-axis
     */
    public ChessField(FieldColor fieldColor, int column, int row) {
        this.fieldColor = fieldColor;
        this.column = column;
        this.row = row;
    }

    public ChessPiece getPiece() {
        return piece;
    }


    public void setPiece(ChessPiece piece) {
        this.piece = piece;
    }

    public void removePiece() {
        this.piece = null;
    }

    public boolean hasPiece() {
        return piece != null;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public FieldColor getFieldColor() {
        return fieldColor;
    }

    public String getSVGPath() {
        return piece.getType().getSVGPath();
    }
}
