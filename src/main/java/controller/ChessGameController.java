package controller;

import javafx.scene.layout.GridPane;
import views.ChessBoardUiComponent;

import java.io.IOException;

public class ChessGameController {
    public ChessGameController() {
    }

    public void showBoard(GridPane pane) throws IOException {
        //TODO: figure style sheet out
        ChessBoardUiComponent boardUiComponent = new ChessBoardUiComponent(this);
        boardUiComponent.prefWidthProperty().bind(pane.widthProperty());
        boardUiComponent.prefHeightProperty().bind(pane.heightProperty());
        pane.add(boardUiComponent, 0, 0);
    }
}
