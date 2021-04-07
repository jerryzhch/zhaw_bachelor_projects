package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.exceptions.ChessFieldNodeIndexOutOfBoundException;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.services.ChessGameLogic;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.util.List;


/**
 * Controller for ChessField
 *
 * @author nitscman
 */
public class ChessFieldControl extends AnchorPane {
    private final ChessField field;
    private final ChessBoardControl chessBoardControl;
    @FXML
    private AnchorPane fieldView;
    @FXML
    private AnchorPane pieceView;

    public ChessFieldControl(ChessField chessField, ChessBoardControl chessBoardControl) throws IOException {
        this.field = chessField;
        this.chessBoardControl = chessBoardControl;
        setBackgroundColor(chessField.getFieldColor().getColor());
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    @FXML
    private void handleOnMouseClicked(MouseEvent event){
        if (this.getStyleClass().contains("movable") || this.getStyleClass().contains("attackable")) {
            movePiece();
        } else {
            setAvailableFields();
        }
    }

    private void movePiece() {
        try {
            ChessGameLogic chessGameLogic = chessBoardControl.getChessGameLogic();
            ChessField chessField = chessGameLogic.getSelectedField();
            ChessFieldControl node = (ChessFieldControl) chessBoardControl.getNodeByRowColumnIndex(chessField.getColumn(), chessField.getRow());
            node.removePiece();
            field.removePiece();
            ChessPiece chessPiece = chessGameLogic.movePiece(field);
            setPiece(chessPiece);
            chessBoardControl.removeMovable();
        } catch (ChessFieldNodeIndexOutOfBoundException e) {
            e.printStackTrace();
        }
    }

    private void setAvailableFields() {
        chessBoardControl.removeMovable();
        if (field.hasPiece()) {
            ChessGameLogic chessGameLogic = chessBoardControl.getChessGameLogic();
            List<ChessField> movableChessFields = chessGameLogic.getMovableFields(field);
            List<ChessField> attackableChessFields = chessGameLogic.getAttackableFields(field);
            movableChessFields.addAll(chessGameLogic.getMovableFieldsAlternativeFirstMove(field));
            try {
                for (ChessField chessField : movableChessFields) {
                    Node node = this.chessBoardControl.getNodeByRowColumnIndex(chessField.getColumn(), chessField.getRow());
                    node.getStyleClass().add("movable");
                }
                for (ChessField chessField : attackableChessFields) {
                    Node node = this.chessBoardControl.getNodeByRowColumnIndex(chessField.getColumn(), chessField.getRow());
                    node.getStyleClass().add("attackable");
                }
            } catch (ChessFieldNodeIndexOutOfBoundException e) {
                e.printStackTrace();
            }
        }
    }

    private void setBackgroundColor(Color color) {
        this.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    private void initialize() {
        this.setMinHeight(40);
        this.setMinWidth(40);
        if (field.hasPiece()) {
            setPiece(field.getPiece());
        }
    }

    /**
     * removes the piece from the field
     */
    public void removePiece() {
        pieceView.getStyleClass().remove(getPiece().getImage());
        pieceView.getStyleClass().remove(getPiece().getPlayer().getColor());
    }

    public ChessPiece getPiece() {
        return field.getPiece();
    }

    /**
     * removes if necessary and set new piece
     *
     * @param piece the new piece
     */
    private void setPiece(ChessPiece piece) {
        pieceView.getStyleClass().add(piece.getImage());
        pieceView.getStyleClass().add(piece.getPlayer().getColor());
    }
}
