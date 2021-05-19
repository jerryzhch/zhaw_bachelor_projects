package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.player.Player;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controller to do Dynamic Mode Configuration - create Config
 *
 * @author nitscman
 */
public class NewConfigDialogController extends GridPane {
    private final Logger LOGGER = Logger.getLogger(NewConfigDialogController.class.getName());

    @FXML
    public TextField playerName1;

    @FXML
    public TextField configName;

    @FXML
    public TextField playerName2;

    private GameConfiguratorController mainWindow;
    private GameConfig config;
    private Popup stage;
    private String[] playerNames = new String[]{};


    public void initialize() {
        this.config = new GameConfig();
        this.playerNames = this.config.getPlayers().keySet().toArray(new String[0]);
    }

    public void setMainWindow(GameConfiguratorController gameConfiguratorController) {
        this.mainWindow = gameConfiguratorController;
    }

    /**
     * Updates config with ui values
     *
     * @param mouseEvent FXML
     */
    public void saveConfig(MouseEvent mouseEvent) throws ServiceNotInitializedException, IOException {
        String name = configName.getText();
        String pName1 = playerName1.getText();
        String pName2 = playerName2.getText();
        if (name.length() > 0 && pName1.length() > 0 && pName2.length() > 0 && !(pName1.equalsIgnoreCase(pName2))) {
            this.config.setConfigName(name);
            Player p1 = this.config.getPlayers().get(playerNames[0]);
            Player p2 = this.config.getPlayers().get(playerNames[1]);
            this.config.getPlayers().remove(playerNames[0]);
            this.config.getPlayers().remove(playerNames[1]);

            p1.setName(pName1);
            p2.setName(pName2);

            this.config.getPlayers().put(p1.getName(), p1);
            this.config.getPlayers().put(p2.getName(), p2);

            ConfigFileService.saveGameConfig(this.config.getConfigName(), config);

            mainWindow.reloadConfigs();
            mainWindow.enableBody();
            stage.hide();
        } else {
            LOGGER.log(Level.FINER, "Input Validation failed");
        }
    }

    public void setPopUp(Popup popup) {
        this.stage = popup;
    }

    public void btnCancelClick(MouseEvent mouseEvent) {
        mainWindow.enableBody();
        stage.hide();
    }
}
