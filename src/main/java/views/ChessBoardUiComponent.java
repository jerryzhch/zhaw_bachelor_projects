package views;

import Utils.ViewLoader;
import controller.ChessGameController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import model.ChessBoard;

import java.io.IOException;

public class ChessBoardUiComponent extends GridPane {
    //TODO get via Controller
    private ChessBoard board;
    private double height = 450;
    private double width = 450;
    @FXML
    private TextField text;

    public ChessBoardUiComponent(){

    }
    public ChessBoardUiComponent(ChessGameController controller) throws  IOException{
        board = new ChessBoard();
        ViewLoader.load(this);
    }

    public ChessBoardUiComponent(ChessGameController controller, ChessBoard board) {
        this.board = board;
        //ViewLoader.load(this);
    }

    @FXML
    GridPane boardView;

    @FXML
    private void initialize()  throws IOException {
        text.setText("test");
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
                ChessFieldComponent chessField = new ChessFieldComponent(this.board.getBoard()[i][j]);
                chessField.setMinSize(width / 9, height / 9);
                chessField.getStyleClass().add("chess-field");
                this.add(chessField, i + 1, j + 1);
            }
        }
    }
}