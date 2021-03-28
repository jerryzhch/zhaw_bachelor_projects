package ch.zhaw.pm3.checkmates.mvc.models.chessboard;

import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.Optional;

public class ChessFieldModel extends AnchorPane {

    private Optional<ChessPieceModel> piece;
    private int row;
    private int column;
    private Color color;

    public ChessFieldModel(Color color, int row, int column) {
        this.row = row;
        this.column = column;
        this.color = color;
        this.piece = Optional.empty();
    }

    public ChessFieldModel(Color color, Optional<ChessPieceModel> piece, int row, int column) {
        this.row = row;
        this.column = column;
        this.piece = piece;
        this.color = color;
    }

    public ChessFieldModel(Color color, ChessPieceModel piece, int row, int column) {
        this.row = row;
        this.column = column;
        this.piece = Optional.of(piece);
        this.color = color;
    }

    public Optional<ChessPieceModel> getPiece() {
        return piece;
    }

    public void setPiece(ChessPieceModel piece) {
        this.piece = Optional.of(piece);
    }


    public void setPiece(Optional<ChessPieceModel> piece) {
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

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
