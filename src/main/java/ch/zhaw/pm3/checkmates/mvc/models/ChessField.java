package ch.zhaw.pm3.checkmates.mvc.models;

import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.Optional;

public class ChessField extends AnchorPane {

    private Optional<ChessPiece> piece;
    private int row;
    private int column;
    private Color color;

    public ChessField(Color color, int row, int column) {
        this.row = row;
        this.column = column;
        this.color = color;
        this.piece = Optional.empty();
    }

    public ChessField(Color color, Optional<ChessPiece> piece, int row, int column) {
        this.row = row;
        this.column = column;
        this.piece = piece;
        this.color = color;
    }

    public ChessField(Color color, ChessPiece piece, int row, int column) {
        this.row = row;
        this.column = column;
        this.piece = Optional.of(piece);
        this.color = color;
    }

    public Optional<ChessPiece> getPiece() {
        return piece;
    }

    public void setPiece(ChessPiece piece) {
        this.piece = Optional.of(piece);
    }


    public void setPiece(Optional<ChessPiece> piece) {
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
