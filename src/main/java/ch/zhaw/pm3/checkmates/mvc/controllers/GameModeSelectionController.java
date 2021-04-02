package ch.zhaw.pm3.checkmates.mvc.controllers;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.controllers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.services.GameSetupService;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class GameModeSelectionController implements Initializable {

    private DynamicModeController dynamicModeController;
    private Parent dynamicMode;
    @FXML
    private AnchorPane body;
    @FXML
    private VBox vBoxWrapper;
    @FXML
    private Button btnPlayComputer;

    @FXML
    private Button btnPlayPlayer;

    @FXML
    private Button btnDynamicMode;

    @FXML
    private Button btnInfo;

    @FXML
    private Button btnBack;

    public GameModeSelectionController() throws IOException {
        ViewLoader<DynamicModeController> dynamicModeViewLoader = new ViewLoader<>(ViewType.DynamicMode.getPath());
        dynamicModeController = dynamicModeViewLoader.getController();
        dynamicMode = dynamicModeViewLoader.getRoot();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        btnBack.setVisible(false);
    }

    @FXML
    private void btnBackClick() {
        setNewBody(vBoxWrapper);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) {
        btnBack.setVisible(true);
        setNewBody(dynamicMode);
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        btnBack.setVisible(true);
        int newGameid = GameSetupService.createNewGame();
        ChessBoardControl chessBoardControl = GameSetupService.getGame(newGameid);
        setNewBody(chessBoardControl);
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        btnBack.setVisible(true);
        int newGameid = GameSetupService.createNewGame();
        ChessBoardControl chessBoardControl = GameSetupService.getGame(newGameid);
        setNewBody(chessBoardControl);
    }

    private void setNewBody(Node node) {
        btnBack.setVisible(true);
        body.setTopAnchor(node, 0.0);
        body.setRightAnchor(node, 0.0);
        body.setBottomAnchor(node, 0.0);
        body.setLeftAnchor(node, 0.0);
        body.getChildren().setAll(node);
    }
}
