package ch.zhaw.pm3.checkmates.views;

import ch.zhaw.pm3.checkmates.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.game.ChessGame;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class GameModeSelectionController implements Initializable {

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


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        btnBack.setVisible(false);
    }

    @FXML
    private void btnBackClick() throws IOException {
        setNewBody(vBoxWrapper);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnDynamicModeClick(MouseEvent event) throws IOException {
        btnBack.setVisible(true);
    }

    @FXML
    private void btnInfoClick(MouseEvent event) {

    }

    @FXML
    private void btnPlayComputerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardControl(new ChessGame()));
    }

    @FXML
    private void btnPlayPlayerClick(MouseEvent event) throws IOException {
        setNewBody(new ChessBoardControl(new ChessGame()));
    }

    private void setNewBody(Node node){
        btnBack.setVisible(true);
        body.setTopAnchor(node,0.0);
        body.setRightAnchor(node,0.0);
        body.setBottomAnchor(node,0.0);
        body.setLeftAnchor(node,0.0);
        body.getChildren().setAll(node);
    }

}
