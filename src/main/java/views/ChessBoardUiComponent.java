package views;

import Utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import model.ChessBoard;

public class ChessBoardUiComponent extends GridPane {
    private ChessBoard board;

    public ChessBoardUiComponent() {
        board = new ChessBoard();
        ViewLoader.load(this);
        //this.initialize();
    }

    public ChessBoardUiComponent(ChessBoard board) {
        this.board = board;
        this.setBackground(new Background(new BackgroundFill(new Color(200,200,200, 1), CornerRadii.EMPTY, Insets.EMPTY)));
        ViewLoader.load(this);
    }

    @FXML
    private void initialize() {
        for (int j = 0; j < board.getBoard()[0].length; j++) {
            this.add(new Label(Character.toString ((char) 97 + j)), j+1, 0);
        }
        for (int j = 0; j < board.getBoard()[0].length; j++) {
            this.add(new Label(String.valueOf(j+1)), 0, j+1);
        }
        for (int i = 0; i < board.getBoard().length; i++) {
            for (int j = 0; j < board.getBoard()[0].length; j++) {
                this.add(new ChessFieldComponent(this.board.getBoard()[i][j]), i + 1, j + 1);
            }
        }
    }

}