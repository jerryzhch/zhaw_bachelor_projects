package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;
import ch.zhaw.pm3.checkmates.services.ChessGameHandler;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.io.IOException;
import java.util.Optional;


/**
 * Controller for ChessBoard View
 *
 * @author nitscman
 */
public class ChessBoardControl extends GridPane {
    @FXML
    private GridPane boardView;

    private ChessBoardModel board;
    private double height = 450;
    private double width = 450;
    private ChessGameHandler selectField;

    /**
     * init a ChessBoardUiComponent manually
     * when done call displayComponent on your component
     *
     * @param selectField
     */
    public ChessBoardControl(ChessGameHandler selectField) throws IOException {
        this.selectField = selectField;
        this.board = new ChessBoardModel();
        selectField.setBoard(this);
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    /**
     * init a ChessBoardUiComponent manually
     * when done call displayComponent on your component
     */
    public ChessBoardControl() throws IOException {
        this.board = new ChessBoardModel();
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    private void initialize() throws IOException {
        this.getStyleClass().add("chess-board");
        this.setMinSize(width, height);
        for (int j = 0; j < board.getBoard()[0].length; j++) {
            createSideLetter(97 + j, j, 0);
            createSideLetter(97 + j, j, 9);
        }

        for (int j = 0; j < board.getBoard()[0].length; j++) {
            createSideNumber(j + 1, j, 0);
            createSideNumber(j + 1, j, 9);
        }

        for (int i = 0; i < board.getBoard().length; i++) {
            for (int j = 0; j < board.getBoard()[0].length; j++) {
                ChessFieldControl chessField = new ChessFieldControl(this.board.getBoard()[i][j], selectField);
                chessField.setMinSize(width / 9, height / 9);
                chessField.getStyleClass().add("chess-field");
                this.add(chessField, i + 1, j + 1);
            }
        }
    }

    public void removeMovable() {
        this.getChildren().forEach(child -> {
            child.getStyleClass().removeAll("movable");
            child.getStyleClass().removeAll("attackable");
        });
    }

    public ChessBoardModel getBoard() {
        return board;
    }

    public Optional<Node> getChessField(int col, int row) {
        // +1 to both since numbers and letters are also children of this pane
        return getNodeByRowColumnIndex(row + 1, col + 1);
    }

    private Label createSideLetter(int c, int i, int row) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("letter");
        l.setMinWidth(width / 9);
        l.setText(Character.toString((char) c));
        l.setAlignment(Pos.CENTER);
        this.add(l, i + 1, row);
        return l;
    }

    private Label createSideNumber(int c, int i, int col) {
        Label l = new Label();
        l.getStyleClass().add("side-label");
        l.getStyleClass().add("number");
        l.setMinWidth(width / 9);
        l.setText(Integer.toString(c));
        l.setAlignment(Pos.CENTER);
        this.add(l, col, i + 1);
        return l;
    }

    private Optional<Node> getNodeByRowColumnIndex(final int row, final int column) {
        Optional<Node> result = Optional.empty();
        ObservableList<Node> children = this.getChildren();
        for (Node node : children) {
            if (getRowIndex(node) == row && getColumnIndex(node) == column) {
                if (node instanceof ChessFieldControl) {
                    result = Optional.of(node);
                }
                break;
            }
        }
        return result;
    }
}