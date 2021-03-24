package game;

import javafx.scene.layout.GridPane;
import views.ChessBoardController;

import java.io.IOException;

public class ChessGame {
    public ChessGame() {
    }

    public void showBoard(GridPane pane) throws IOException {
        //TODO: figure style sheet out
        ChessBoardController boardUiComponent = new ChessBoardController(this);
        boardUiComponent.prefWidthProperty().bind(pane.widthProperty());
        boardUiComponent.prefHeightProperty().bind(pane.heightProperty());
        pane.add(boardUiComponent, 0, 0);
    }
}
