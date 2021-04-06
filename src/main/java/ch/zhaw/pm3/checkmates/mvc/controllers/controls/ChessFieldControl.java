package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessFieldModel;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPieceModel;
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
    private final ChessFieldModel field;
    private final ChessBoardControl chessBoardControl;
    @FXML
    private AnchorPane fieldView;
    @FXML
    private AnchorPane pieceView;

    public ChessFieldControl(ChessFieldModel chessFieldModel, ChessBoardControl chessBoardControl) throws IOException {
        this.field = chessFieldModel;
        this.chessBoardControl = chessBoardControl;
        setBackgroundColor(chessFieldModel.getFieldColor().getColor());
        ViewLoader.load(this, ViewType.ChessField);
        initialize();
    }

    @FXML
    private void handleOnMouseClicked(MouseEvent event) throws NoSuchMethodException {
        if(this.getStyleClass().contains("movable") || this.getStyleClass().contains("attackable")){
            movePiece();
        }
        else{
            setAvailableFields();
        }
    }

    private void movePiece(){
        ChessGameLogic chessGameLogic = chessBoardControl.getChessGameLogic();
        ChessFieldModel chessFieldModel = chessGameLogic.getSelectedField();
        ChessFieldControl node = (ChessFieldControl) chessBoardControl.getChessFieldNode(chessFieldModel.getColumn(), chessFieldModel.getRow());
        node.removePiece();
        field.removePiece();
        ChessPieceModel chessPieceModel = chessGameLogic.movePiece(field);
        setPiece(chessPieceModel);
        chessBoardControl.removeMovable();
    }

    private void setAvailableFields() {
        chessBoardControl.removeMovable();
        if (field.hasPiece()) {
            ChessGameLogic chessGameLogic = chessBoardControl.getChessGameLogic();
            List<ChessFieldModel> movableChessFields = chessGameLogic.getMovableFields(field);
            List<ChessFieldModel> attackableChessFields = chessGameLogic.getAttackableFields(field);
            movableChessFields.addAll(chessGameLogic.getMovableFieldsAlternativeFirstMove(field));
            for (ChessFieldModel chessFieldModel : movableChessFields) {
                Node node = this.chessBoardControl.getChessFieldNode(chessFieldModel.getColumn(), chessFieldModel.getRow());
                node.getStyleClass().add("movable");
            }
            for (ChessFieldModel chessFieldModel : attackableChessFields) {
                Node node = this.chessBoardControl.getChessFieldNode(chessFieldModel.getColumn(), chessFieldModel.getRow());
                node.getStyleClass().add("attackable");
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

    public ChessPieceModel getPiece() {
        return field.getPiece();
    }

    /**
     * removes if necessary and set new piece
     *
     * @param piece the new piece
     */
    private void setPiece(ChessPieceModel piece) {
        pieceView.getStyleClass().add(piece.getImage());
        pieceView.getStyleClass().add(piece.getPlayer().getColor());
    }
}
