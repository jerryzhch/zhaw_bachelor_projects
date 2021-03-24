package views;

import Utils.ViewLoader;
import game.ChessGame;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class GameModeSelectionController extends VBox {
    private StartController startController = null;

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
    public GameModeSelectionController(StartController startController) throws IOException {
        ViewLoader.load(this);
        this.startController = startController;
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) throws IOException {
        setNewBody(new DynamicModeController());
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardController(new ChessGame()));
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardController(new ChessGame()));
    }

    private void setNewBody(Node node){
        AnchorPane anchorPane = (AnchorPane) this.getParent();
        startController.getButtonBack().setVisible(true);
        AnchorPane.setTopAnchor(node,0.0);
        AnchorPane.setRightAnchor(node,0.0);
        AnchorPane.setBottomAnchor(node,0.0);
        AnchorPane.setLeftAnchor(node,0.0);
        anchorPane.getChildren().setAll(node);
    }
}
