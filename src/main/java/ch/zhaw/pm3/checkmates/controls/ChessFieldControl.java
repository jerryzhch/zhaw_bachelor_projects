package ch.zhaw.pm3.checkmates.controls;

import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import ch.zhaw.pm3.checkmates.mvc.models.ChessField;
import ch.zhaw.pm3.checkmates.mvc.models.ChessPiece;

import java.io.IOException;
import java.util.Optional;

public class ChessFieldControl extends AnchorPane {
    private ChessField field;
    private Pane piece;

    public ChessFieldControl(Color color, int row, int column) throws IOException {
        this.field = new ChessField(color, row, column);
        setBackgroundColor(color);
    }

    public ChessFieldControl(Color color, ChessPiece piece, int row, int column)  throws IOException  {
        this.field = new ChessField(color, piece, row, column);
        setBackgroundColor(color);
    }

    public ChessFieldControl(ChessField chessField)  throws IOException {
        ViewLoader.load(this);
        this.field = new ChessField(chessField.getColor(), chessField.getPiece(), chessField.getRow(), chessField.getColumn());
        setBackgroundColor(chessField.getColor());
    }

    public void setBackgroundColor(Color color) {
        this.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    @FXML
    private void initialize() {
        this.setMinHeight(40);
        this.setMinWidth(40);
        this.getStyleClass().add("side-label");
        this.piece = new Pane();

        if (field.getPiece().isPresent()) {
            BackgroundImage img = new BackgroundImage(new Image(field.getPiece().get().getImage()),
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    BackgroundSize.DEFAULT);
            piece.setBackground(new Background(img));
        }

        this.getChildren().add(this.piece);

    }

    public Optional<ChessPiece> getPiece() {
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

    public int getColumn() {
        return this.field.getColumn();
    }

    public void setColumn(int column) {
        this.field.setColumn(column);
    }

}
