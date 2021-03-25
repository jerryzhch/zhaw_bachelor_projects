package ch.zhaw.pm3.checkmates.controls;

import ch.zhaw.pm3.checkmates.game.ChessGame;
import ch.zhaw.pm3.checkmates.model.ChessBoard;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;


import java.io.IOException;

public class ChessBoardControl extends GridPane {
    //TODO get via Controller
    private ChessBoard board;

    public ChessBoardControl(){

    }
    public ChessBoardControl(ChessGame controller) throws  IOException{
        board = new ChessBoard();
        ViewLoader.load(this);
    }

    @FXML
    private GridPane boardView;

    @FXML
    private void initialize()  throws IOException {
        this.getStyleClass().add("chess-board");
        double height = 600;
        double width = 600;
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
                ChessFieldControl chessField = new ChessFieldControl(this.board.getBoard()[i][j]);
                chessField.setMinSize(width / 9, height / 9);
                chessField.getStyleClass().add("chess-field");
                this.add(chessField, i + 1, j + 1);
            }
        }
    }
}