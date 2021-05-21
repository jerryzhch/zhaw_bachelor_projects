package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.App;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Main View
 *
 * @author acharsaf
 */
public class GameModeSelectionController extends Pane {
    private final Logger LOGGER = Logger.getLogger(GameModeSelectionController.class.getName());
    @FXML
    public AnchorPane cssBody;
    @FXML
    private AnchorPane body;
    @FXML
    private GridPane GrdPlayMode;
    @FXML
    private Button btnBack;

    /**
     * constructor initializes dynamicMode View and its controller
     */
    public GameModeSelectionController() {
    }

    public void setNewBody(Node node) {
        LOGGER.log(Level.INFO, "Setting Body in Selection Controller");
        btnBack.setVisible(true);
        AnchorPane.setTopAnchor(node, 0.0);
        AnchorPane.setRightAnchor(node, 0.0);
        AnchorPane.setBottomAnchor(node, 0.0);
        AnchorPane.setLeftAnchor(node, 0.0);
        body.getChildren().setAll(node);
    }

    public void enableBody() {
        cssBody.setDisable(false);
    }

    @FXML
    private void btnBackClick() {
        LOGGER.log(Level.INFO, "Going Back");
        setNewBody(GrdPlayMode);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) throws IOException {
        LOGGER.log(Level.INFO, "Loading Dynamic Mode UI");
        ViewLoader<GameConfiguratorController> gameConfiguratorControllerViewLoader = new ViewLoader<>(ViewType.GameConfigurator.getPath());
        gameConfiguratorControllerViewLoader.getController().setBody(cssBody);
        setNewBody(gameConfiguratorControllerViewLoader.getRoot());
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPuzzleClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        LOGGER.log(Level.INFO, "Loading ChessBoard Mode UI vs Computer");
        ChessBoardController chessBoardControl = new ChessBoardController();
        setNewBody(chessBoardControl);
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        LOGGER.log(Level.INFO, "Loading ChessBoard Mode UI vs Player");
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.GameCreationDialog.getPath()));
        Parent root1 = fxmlLoader.load();
        ((GameCreationDialogController) fxmlLoader.getController()).setMainWindow(this);
        Popup popup = new Popup();
        ((GameCreationDialogController) fxmlLoader.getController()).setPopUp(popup);
        popup.getContent().add(root1);
        cssBody.setDisable(true);
        popup.show(btnBack.getScene().getWindow());
    }

}
