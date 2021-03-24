package views;



import Utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;


public class StartController extends AnchorPane {

    private GameModeSelectionController gameModeSelectionController = null;
    @FXML
    private AnchorPane body;

    @FXML
    private Button btnBack;
    /**
     * the constructor for the starting view
     * @throws IOException
     */
    public StartController() throws IOException {
        ViewLoader.load(this);
        gameModeSelectionController = new GameModeSelectionController(this);
        body.getChildren().setAll(gameModeSelectionController);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnBackClick(){
        btnBack.setVisible(false);
        body.getChildren().setAll(gameModeSelectionController);
    }

    /**
     * Gets the Button Back for the reference
     */
    public Button getButtonBack() {
        return btnBack;
    }
}
