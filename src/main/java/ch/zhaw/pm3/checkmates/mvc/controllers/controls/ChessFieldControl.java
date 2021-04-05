package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.events.FieldSelectedEvent;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessFieldModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.services.ChessGameHandler;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.event.EventType;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.util.Optional;


/**
 * Controller for ChessField
 *
 * @author nitscman
 */
public class ChessFieldControl extends AnchorPane {
    private final ChessFieldModel field;
    private final ChessGameHandler selectField;
    @FXML
    AnchorPane fieldView;
    @FXML
    AnchorPane pieceView;

    public ChessFieldControl(ChessFieldModel chessFieldModel, ChessGameHandler selectField) throws IOException {
        this.field = new ChessFieldModel(chessFieldModel.getColor(),
                chessFieldModel.getPiece().isPresent() ? chessFieldModel.getPiece().get() : null,
                chessFieldModel.getRow(),
                chessFieldModel.getColumn());
        this.selectField = selectField;
        setBackgroundColor(chessFieldModel.getColor());
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    @FXML
    private void handleOnMouseClicked(MouseEvent event) throws NoSuchMethodException {
        selectField.handle(new FieldSelectedEvent(EventType.ROOT, this));
    }

    private void setBackgroundColor(Color color) {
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

    /**
     * removes the piece from the field
     */
    public void removePiece() {
        if (getPiece().isPresent()) {
            pieceView.getStyleClass().remove(getPiece().get().getImage());
            pieceView.getStyleClass().remove(getPiece().get().getPlayer().getColor());
            this.field.setPiece(null);
        }
    }

    public Optional<ChessPieceModel> getPiece() {
        return field.getPiece();
    }

    /**
     * removes if necessary and set new piece
     *
     * @param piece the new piece
     */
    public void setPiece(ChessPieceModel piece) {
        if (this.field.getPiece().isPresent()) {
            pieceView.getStyleClass().remove(field.getPiece().get().getImage());
            pieceView.getStyleClass().remove(field.getPiece().get().getPlayer().getColor());
        }

        this.field.setPiece(piece);
        pieceView.getStyleClass().add(piece.getImage());
        pieceView.getStyleClass().add(piece.getPlayer().getColor());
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
