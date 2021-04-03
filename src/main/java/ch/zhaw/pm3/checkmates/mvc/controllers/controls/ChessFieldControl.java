package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.events.FieldSelectedEvent;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessFieldModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.event.EventHandler;
import javafx.event.EventType;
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
    private EventHandler selectField;

    public ChessFieldControl(Color color, int row, int column, EventHandler selectField) throws IOException {
        this.selectField = selectField;
        this.field = new ChessFieldModel(color, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    public ChessFieldControl(Color color, ChessPieceModel piece, int row, int column, EventHandler selectField) throws IOException {
        this.selectField = selectField;

        this.field = new ChessFieldModel(color, piece, row, column);
        setBackgroundColor(color);
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    public ChessFieldControl(ChessFieldModel chessFieldModel, EventHandler selectField) throws IOException {
        this.field = new ChessFieldModel(chessFieldModel.getColor(), chessFieldModel.getPiece(), chessFieldModel.getRow(), chessFieldModel.getColumn());
        this.selectField = selectField;
        setBackgroundColor(chessFieldModel.getColor());
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    @FXML
    private void handleOnMouseClicked(MouseEvent event) throws NoSuchMethodException {
        selectField.handle(new FieldSelectedEvent(EventType.ROOT, this));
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

    public void setPiece(ChessPieceModel piece) {
        if (this.field.getPiece().isPresent()) {
            pieceView.getStyleClass().remove(field.getPiece().get().getImage());
            pieceView.getStyleClass().remove(field.getPiece().get().getPlayer().getColor());
        }

        this.field.setPiece(piece);
        pieceView.getStyleClass().add(piece.getImage());
        pieceView.getStyleClass().add(piece.getPlayer().getColor());
    }

    public void removePiece() {
        if (getPiece().isPresent()) {
            pieceView.getStyleClass().remove(getPiece().get().getImage());
            pieceView.getStyleClass().remove(getPiece().get().getPlayer().getColor());
            this.field.setPiece(Optional.empty());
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
