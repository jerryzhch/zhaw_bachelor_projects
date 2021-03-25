package ch.zhaw.pm3.checkmates.mvc.controllers;

import ch.zhaw.pm3.checkmates.mvc.models.ChessField;
import ch.zhaw.pm3.checkmates.mvc.models.ChessPiece;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.Optional;

public class ChessFieldController extends AnchorPane {
    @FXML
    AnchorPane fieldView;

    @FXML
    AnchorPane pieceView;

    private ChessField field;

    public ChessFieldController(Color color, int row, int column) throws IOException {
        this.field = new ChessField(color, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, "ChessField");
    }

    public ChessFieldController(Color color, ChessPiece piece, int row, int column) throws IOException {
        this.field = new ChessField(color, piece, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, "ChessField");
    }

    public ChessFieldController(ChessField chessField) {
        this.field = new ChessField(chessField.getColor(), chessField.getPiece(), chessField.getRow(), chessField.getColumn());
        setBackgroundColor(chessField.getColor());
        ViewLoader.load(this, "ChessField");
    }

    public void setBackgroundColor(Color color) {
        this.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    @FXML
    private void initialize() {
        this.setMinHeight(40);
        this.setMinWidth(40);

        if (field.getPiece().isPresent()) {
                /*BackgroundImage img = new BackgroundImage(new Image("/" + field.getPiece().get().getImage()),
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        new BackgroundSize(20, 20, false, false, true, false));
                pieceView.setBackground(new Background(img));
                */
            pieceView.getStyleClass().add(field.getPiece().get().getType().image);
            pieceView.getStyleClass().add(field.getPiece().get().getPlayer().label);
        }
    }

    public Optional<ChessPiece> getPiece() {
        return field.getPiece();
    }

    public void setPiece(@NotNull ChessPiece piece) {
        this.field.setPiece(piece);
        pieceView.getStyleClass().add(field.getPiece().get().getType().image);
        pieceView.getStyleClass().add(field.getPiece().get().getPlayer().label);
    }


    public void capturePiece(@NotNull ChessPiece piece) {
        if (this.field.getPiece().isPresent()) {
            pieceView.getStyleClass().remove(this.field.getPiece().get().getType().image);
            pieceView.getStyleClass().remove(this.field.getPiece().get().getPlayer().label);

            this.field.setPiece(piece);
            pieceView.getStyleClass().add(field.getPiece().get().getType().image);
            pieceView.getStyleClass().add(field.getPiece().get().getPlayer().label);

        }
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

    @FXML
    private void handleOnMouseClicked(MouseEvent event) {
        System.out.println("You clicked");
    }
}
