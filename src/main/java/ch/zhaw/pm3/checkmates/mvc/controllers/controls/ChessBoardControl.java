package ch.zhaw.pm3.checkmates.mvc.controllers.controls;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessBoardModel;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.io.IOException;


public class ChessBoardControl extends GridPane {
    @FXML
    private GridPane boardView;
    //TODO get via Controller
    private ChessBoardModel board;
    private double height = 450;
    private double width = 450;

    public ChessBoardControl() throws IOException {
        board = new ChessBoardModel();
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    /**
     * init a ChessBoardUiComponent manually
     * when done call displayComponent on your component
     *
     * @param board The initial Chessboard
     */
    public ChessBoardControl(ChessBoardModel board) throws IOException {
        this.board = board;
        ViewLoader.load(this, ViewType.ChessBoard);
        initialize();
    }

    private void initialize() throws IOException {
        this.getStyleClass().add("chess-board");
        this.setMinSize(width, height);
        for (int j = 0; j < board.getBoard()[0].length; j++) {
            Label letterTop = createSideLetter(97 + j, j, 0);
            Label letterBot = createSideLetter(97 + j, j, 9);
        }

        for (int j = 0; j < board.getBoard()[0].length; j++) {
            Label numberLeft = createSideNumber(j + 1, j, 0);
            Label numberRight = createSideNumber(j + 1, j, 9);
        }

        for (int i = 0; i < board.getBoard().length; i++) {
            for (int j = 0; j < board.getBoard()[0].length; j++) {
                ChessFieldControl chessField = new ChessFieldControl(this.board.getBoard()[i][j]);
                chessField.setMinSize(width / 9, height / 9);
                chessField.getStyleClass().add("chess-field");

                //TODO: remove later
                chessField.setPiece(new ChessPieceModel(PieceType.PAWN, j % 2 == 1 ? PlayerColor.WHITE : PlayerColor.BLACK));

                this.add(chessField, i + 1, j + 1);
            }
        }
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
}