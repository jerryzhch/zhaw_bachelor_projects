package ch.zhaw.pm3.checkmates.controls;

import ch.zhaw.pm3.checkmates.game.ChessGameService;
import ch.zhaw.pm3.checkmates.mvc.models.ChessBoard;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;


import java.io.IOException;

public class ChessBoardControl extends GridPane {
    //TODO get via Controller
    private ChessBoard board;

    public ChessBoardControl() throws IOException {
    }
    public ChessBoardControl(ChessGameService controller) throws  IOException{
        board = new ChessBoard();
    }

    @FXML
    private GridPane boardView;

    @FXML
    private void initialize()  throws IOException {

    }
}