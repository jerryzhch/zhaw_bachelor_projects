package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.services.ChessGameLogic;
import ch.zhaw.pm3.checkmates.services.GameSetupService;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.util.List;


/**
 * Controller for ChessBoard View
 *
 * @author nitscman
 */
public class ChessBoardControl extends GridPane {
    @FXML

    private final ChessGameLogic chessGameLogic;
    private final Double size = 700.0;
    /**
     * init a ChessBoardUiComponent manually
     * when done call displayComponent on your component
     *
     */
    public ChessBoardControl() throws IOException {
        int gameId = GameSetupService.createNewGame();
        chessGameLogic = GameSetupService.getGame(gameId);
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }


    private void initialize() throws IOException {
        this.getStyleClass().add("chess-board");
        this.setMinSize(size, size);
        for (int i = 0; i < chessGameLogic.getChessBoardSize(); i++) {
            createSideLetter(97 + i, i, 7);
            createSideNumber( 0, i);
            for (int j = 0; j < chessGameLogic.getChessBoardSize(); j++) {
                ChessFieldControl chessFieldControl = new ChessFieldControl(chessGameLogic.getChessField(i,j),this);
                chessFieldControl.setMinSize(size / 9, size / 9);
                chessFieldControl.getStyleClass().add("chess-field");
                this.add(chessFieldControl, i , j);
            }
        }
    }

    public ChessGameLogic getChessGameLogic(){
        return chessGameLogic;
    }

    public void removeMovable() {
        this.getChildren().forEach(child -> {
            child.getStyleClass().removeAll("movable");
            child.getStyleClass().removeAll("attackable");
        });
    }


    public Node getChessFieldNode(int col, int row) {
        // +1 to both since numbers and letters are also children of this pane
        return getNodeByRowColumnIndex(row, col);
    }

    private void createSideLetter(int character,int col, int row) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("letter");
        l.setText(Character.toString((char)character));
        l.setAlignment(Pos.BOTTOM_LEFT);
        this.add(l, col, row);
    }

    private void createSideNumber(int col, int row) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("number");
        l.setText(Integer.toString(8 - row));
        l.setAlignment(Pos.BOTTOM_RIGHT);
        this.add(l, col, row);
    }

    private Node getNodeByRowColumnIndex(final int row, final int column) {
        List<Node> children = this.getChildren();
        for (Node node : children) {
            if (getRowIndex(node) == row && getColumnIndex(node) == column) {
                if (node instanceof ChessFieldControl) {
                    return node;
                }
            }
        }
        return null;
    }
}