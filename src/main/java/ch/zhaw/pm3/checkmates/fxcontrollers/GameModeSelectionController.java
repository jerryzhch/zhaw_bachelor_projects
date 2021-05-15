package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.App;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.fxcontrollers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class GameModeSelectionController implements Initializable {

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

    /**
     * method called on controller creation
     *
     * @param location  location of the FXML file
     * @param resources TODO add desc
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        btnBack.setVisible(false);
    }

    @FXML
    private void btnBackClick() {
        setNewBody(GrdPlayMode);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) throws IOException {
        ViewLoader<GameConfiguratorController> dynamicModeViewLoader = new ViewLoader<>(ViewType.GameConfigurator.getPath());
        GameConfiguratorController dynamicModeController = dynamicModeViewLoader.getController();
        setNewBody(dynamicModeViewLoader.getRoot());
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        ChessBoardControl chessBoardControl = new ChessBoardControl();
        setNewBody(chessBoardControl);
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.GameCreationDialog.getPath()));
        Parent root1 = fxmlLoader.load();
        ((GameCreationDialogController) fxmlLoader.getController()).setMainWindow(this);

        Scene secondScene = new Scene(root1, 600, 600);
        Stage newWindow = new Stage();
        ((GameCreationDialogController) fxmlLoader.getController()).setStage(newWindow);

        newWindow.initStyle(StageStyle.UNDECORATED);
        newWindow.initModality(Modality.APPLICATION_MODAL);

        newWindow.setTitle("Game Setup");
        newWindow.setScene(secondScene);

        newWindow.setX(200);
        newWindow.setY(100);

        newWindow.show();
    }

    //TODO service
    public void setNewBody(Node node) {
        btnBack.setVisible(true);
        AnchorPane.setTopAnchor(node, 0.0);
        AnchorPane.setRightAnchor(node, 0.0);
        AnchorPane.setBottomAnchor(node, 0.0);
        AnchorPane.setLeftAnchor(node, 0.0);
        body.getChildren().setAll(node);
    }
}
