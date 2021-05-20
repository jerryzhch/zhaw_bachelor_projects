package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controller for GameCreationDialog
 *
 * @author nitscman
 */
public class GameCreationDialogController extends GridPane {
    private final ObservableList<String> configOptions = FXCollections.observableArrayList();
    private final ObservableList<String> playerOptions = FXCollections.observableArrayList("White", "Black");
    private final Logger LOGGER = Logger.getLogger(GameCreationDialogController.class.getName());

    private GameModeSelectionController mainWindow;
    private Popup stage;

    @FXML
    private ComboBox<String> configSelection;

    @FXML
    private ComboBox<String> startingPlayer;

    @FXML
    private GridPane startingPlayerBox;

    public GameCreationDialogController() {
        mainWindow = null;
    }

    public void initialize() {
        configOptions.add("default");
        try {
            configOptions.addAll(ConfigFileService.getGameConfigs().keySet());
        } catch (ServiceNotInitializedException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }

        configSelection.setItems(configOptions);
        startingPlayer.setItems(playerOptions);
        configSelection.getSelectionModel().select(0);

        configSelection.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (configSelection.getSelectionModel().getSelectedIndex() != 0) {
                playerOptions.clear();
                try {
                    playerOptions.addAll(ConfigFileService.getGameConfig(newValue).getPlayers().keySet());
                } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                    LOGGER.log(Level.SEVERE, e.getMessage());
                }
                startingPlayer.getSelectionModel().select(0);
                startingPlayerBox.setVisible(true);
            } else {
                startingPlayerBox.setVisible(false);
            }

        });
    }

    /**
     * starts game
     *
     * @throws IOException if Configs could not be read
     */
    @FXML
    public void startGame() throws IOException {
        ChessBoardController chessBoardControl = null;

        if (configSelection.getSelectionModel().getSelectedIndex() != 0) {
            try {
                String[] players = new String[playerOptions.size()];
                players[0] = startingPlayer.getSelectionModel().getSelectedItem();
                players[1] = playerOptions.get(1 - startingPlayer.getSelectionModel().getSelectedIndex());
                LOGGER.log(Level.INFO, "Start Game");
                GameConfig config = ConfigFileService.getGameConfig(configSelection.getSelectionModel().getSelectedItem());

                chessBoardControl = new ChessBoardController(config, players);
            } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                LOGGER.log(Level.SEVERE, e.getMessage());
            }
        } else {
            chessBoardControl = new ChessBoardController();
        }

        mainWindow.setNewBody(chessBoardControl);
        mainWindow.enableBody();
        stage.hide();
    }

    public void setMainWindow(GameModeSelectionController gameModeSelectionController) {
        mainWindow = gameModeSelectionController;
    }

    public void btnCancelClick(MouseEvent mouseEvent) {
        mainWindow.enableBody();
        stage.hide();
    }

    public void setPopUp(Popup popup) {
        this.stage = popup;
    }

    @FXML
    private void btnStartGameClick(MouseEvent event) throws IOException {
        startGame();
    }
}

