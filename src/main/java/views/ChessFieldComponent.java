package views;

import Utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import model.ChessField;
import model.ChessPiece;

public class ChessFieldComponent extends Pane {

    private ChessField field;

    public ChessFieldComponent(Color color, int row, int column) {
        //ViewLoader.load(this);
        this.field = new ChessField(color, row, column);
        setBackgroundColor(color);
    }

    public ChessFieldComponent(Color color, ChessPiece piece, int row, int column) {
        //ViewLoader.load(this);
        this.field = new ChessField(color, piece, row, column);
        setBackgroundColor(color);
    }

    public ChessFieldComponent(ChessField chessField) {
        this.field = new ChessField(chessField.getColor(), chessField.getPiece(), chessField.getRow(), chessField.getColumn());
        setBackgroundColor(chessField.getColor());
    }

    public void setBackgroundColor(Color color) {
        this.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    public ChessPiece getPiece() {
        return field.getPiece();
    }

    public void setPiece(ChessPiece piece) {
        this.field.setPiece(piece);
    }

    public int getRow() {
        return this.field.getRow();
    }

    public void setRow(int row) {
        this.field.setRow(row);
    }


    @FXML
    private AnchorPane fieldView;

    public int getColumn() {
        return this.field.getColumn();
    }

    public void setColumn(int column) {
        this.field.setColumn(column);
    }
}
