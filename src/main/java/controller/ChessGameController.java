package controller;

import javafx.scene.layout.GridPane;
import views.ChessBoardUiComponent;

public class ChessGameController {
    public ChessGameController() {
    }

    public void showBoard(GridPane pane) {
        //TODO: figure style sheet out
        ChessBoardUiComponent boardUiComponent = new ChessBoardUiComponent(this);
        boardUiComponent.prefWidthProperty().bind(pane.widthProperty());
        boardUiComponent.prefHeightProperty().bind(pane.heightProperty());
        pane.add(boardUiComponent, 0, 0);
    }
}
