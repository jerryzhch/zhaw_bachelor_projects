package ch.zhaw.pm3.checkmates.models.chessboard;


import ch.zhaw.pm3.checkmates.enums.FieldColor;


/**
 * Model of ChessField
 *
 * @author nitscman
 */
public class ChessFieldModel {

    private ChessPieceModel piece;
    private FieldColor fieldColor;
    private int column;
    private int row;

    public ChessFieldModel(FieldColor fieldColor, int column, int row) {
        this.fieldColor = fieldColor;
        this.column = column;
        this.row = row;
    }

    public ChessPieceModel getPiece() {
        return piece;
    }


    public void setPiece(ChessPieceModel piece) {
        this.piece = piece;
    }

    public void removePiece(){
        this.piece = null;
    }

    public boolean hasPiece(){
        return piece != null;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public FieldColor getFieldColor(){
        return fieldColor;
    }
}
