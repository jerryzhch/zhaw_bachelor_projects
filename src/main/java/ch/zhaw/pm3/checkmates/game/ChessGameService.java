package ch.zhaw.pm3.checkmates.game;

import javafx.scene.layout.GridPane;
import ch.zhaw.pm3.checkmates.controls.ChessBoardControl;

import java.io.IOException;

public class ChessGameService {
    public ChessGameService() {
    }

    public void showBoard(GridPane pane) throws IOException {
        //TODO: figure style sheet out
        /*ChessBoardControl boardUiComponent = new ChessBoardControl(this);
        boardUiComponent.prefWidthProperty().bind(pane.widthProperty());
        boardUiComponent.prefHeightProperty().bind(pane.heightProperty());
        pane.add(boardUiComponent, 0, 0);*/
    }
}
