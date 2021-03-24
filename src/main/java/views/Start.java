package views;



import Utils.ViewLoader;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;


public class Start extends AnchorPane {

    private GameModeSelection gameModeSelection = null;
    @FXML
    private AnchorPane body;

    @FXML
    private Button btnBack;
    /**
     * the constructor for the starting view
     * @throws IOException
     */
    public Start() throws IOException {
        ViewLoader.load(this);
        gameModeSelection = new GameModeSelection(this);
        body.getChildren().setAll(gameModeSelection);
        btnBack.setVisible(false);
    }

    @FXML
    private void btnBackClick(){
        btnBack.setVisible(false);
        body.getChildren().setAll(gameModeSelection);
    }

    /**
     * Gets the Button Back for the reference
     */
    public Button getButtonBack() {
        return btnBack;
    }
}
