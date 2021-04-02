package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessFieldModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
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

public class ChessFieldControl extends AnchorPane {
    @FXML
    AnchorPane fieldView;

    @FXML
    AnchorPane pieceView;
    private ChessFieldModel field;

    public ChessFieldControl(Color color, int row, int column) throws IOException {
        this.field = new ChessFieldModel(color, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    public ChessFieldControl(Color color, ChessPieceModel piece, int row, int column) throws IOException {
        this.field = new ChessFieldModel(color, piece, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    public ChessFieldControl(ChessFieldModel chessFieldModel) throws IOException {
        this.field = new ChessFieldModel(chessFieldModel.getColor(), chessFieldModel.getPiece(), chessFieldModel.getRow(), chessFieldModel.getColumn());
        setBackgroundColor(chessFieldModel.getColor());
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    @FXML
    private void handleOnMouseClicked(MouseEvent event) {
        System.out.println("Field is " + field.getColor().toString());
        if (field.getPiece().isPresent()) {
            System.out.println("Piece is " + field.getPiece().get().getPlayer().getColor() + " " + field.getPiece().get().getType().toString());
        } else {
            System.out.println("Field has no Piece");
        }
    }

    public void setBackgroundColor(Color color) {
        this.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    private void initialize() {
        this.setMinHeight(40);
        this.setMinWidth(40);

        if (field.getPiece().isPresent()) {
            pieceView.getStyleClass().add(field.getPiece().get().getImage());
            pieceView.getStyleClass().add(field.getPiece().get().getPlayer().getColor());
        }
    }

    public Optional<ChessPieceModel> getPiece() {
        return field.getPiece();
    }

    public void setPiece(@NotNull ChessPieceModel piece) {
        this.field.setPiece(piece);
        pieceView.getStyleClass().add(piece.getImage());
        pieceView.getStyleClass().add(piece.getPlayer().getColor());
    }


    public void capturePiece(@NotNull ChessPieceModel piece) {
        if (this.field.getPiece().isPresent()) {
            pieceView.getStyleClass().remove(field.getPiece().get().getImage());
            pieceView.getStyleClass().remove(field.getPiece().get().getPlayer().getColor());

            this.field.setPiece(piece);
            pieceView.getStyleClass().add(field.getPiece().get().getImage());
            pieceView.getStyleClass().add(field.getPiece().get().getPlayer().getColor());

        }
    }


    public void promotePiece(@NotNull ChessPieceModel piece) {
        //TODO add view for user to select promotion
        setPiece(new ChessPieceModel(PieceType.QUEEN, piece.getPlayer()));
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
