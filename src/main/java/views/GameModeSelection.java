package views;

import Utils.ViewLoader;
import controller.ChessGameController;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class GameModeSelection extends VBox {
    private Start start = null;

    @FXML
    private Button btnPlayComputer;

    @FXML
    private Button btnPlayPlayer;

    @FXML
    private Button btnDynamicMode;

    @FXML
    private Button btnInfo;

    /**
     * the GameModController for the Control loaded on application start
     * @throws IOException
     */
    public GameModeSelection(Start start) throws IOException {
        ViewLoader.load(this);
        this.start = start;
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) throws IOException {
        setNewBody(new DynamicMode());
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardUiComponent(new ChessGameController()));
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardUiComponent(new ChessGameController()));
    }

    private void setNewBody(Node node){
        AnchorPane anchorPane = (AnchorPane) this.getParent();
        start.getButtonBack().setVisible(true);
        anchorPane.getChildren().setAll(node);
    }
}
