package views;

import Utils.ViewLoader;
import game.ChessGame;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import model.ChessBoard;

import java.io.IOException;

public class ChessBoardController extends GridPane {
    //TODO get via Controller
    private ChessBoard board;
    private double height = 450;
    private double width = 450;

    public ChessBoardController(){

    }
    public ChessBoardController(ChessGame controller) throws  IOException{
        board = new ChessBoard();
        ViewLoader.load(this);
    }

    public ChessBoardController(ChessGame controller, ChessBoard board) {
        this.board = board;
    }

    @FXML
    private GridPane boardView;

    @FXML
    private void initialize()  throws IOException {
        this.getStyleClass().add("chess-board");
        this.setMinSize(width, height);

        for (int j = 0; j < board.getBoard()[0].length; j++) {
            Label letter = new Label(Character.toString((char) 97 + j));
            letter.getStyleClass().add("side-label letter");
            letter.setMinSize(width / 9, height / 9);
            this.add(letter, j + 1, 0);
        }

        for (int j = 0; j < board.getBoard()[0].length; j++) {
            Label number = new Label(String.valueOf(j + 1));
            number.getStyleClass().add("side-label number");
            number.setMinSize(width / 9, height / 9);
            this.add(number, 0, j + 1);
        }

        for (int i = 0; i < board.getBoard().length; i++) {
            for (int j = 0; j < board.getBoard()[0].length; j++) {
                ChessFieldController chessField = new ChessFieldController(this.board.getBoard()[i][j]);
                chessField.setMinSize(width / 9, height / 9);
                chessField.getStyleClass().add("chess-field");
                this.add(chessField, i + 1, j + 1);
            }
        }
    }
}