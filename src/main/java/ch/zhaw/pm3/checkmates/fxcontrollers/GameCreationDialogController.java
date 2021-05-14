package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.fxcontrollers.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

public class GameCreationDialogController extends GridPane {

    ObservableList<String> configOptions = FXCollections.observableArrayList();
    ObservableList<String> playerOptions = FXCollections.observableArrayList("White", "Black");
    private GameModeSelectionController mainWindow;
    private Stage stage;

    @FXML
    private Button cancel;

    @FXML
    private ComboBox<String> configSelection;

    @FXML
    private ComboBox<String> startingPlayer;

    @FXML
    private HBox startingPlayerBox;

    @FXML
    private Button startGame;

    public GameCreationDialogController() {
        mainWindow = null;
    }

    @FXML
    public void initialize() {
        configOptions.add("default");
        try {
            configOptions.addAll(ConfigFileService.getGameConfigs().keySet());
        } catch (ServiceNotInitializedException e) {
            e.printStackTrace();
        }

        configSelection.setItems(configOptions);
        startingPlayer.setItems(playerOptions);
        configSelection.getSelectionModel().select(0);

        configSelection.valueProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (configSelection.getSelectionModel().getSelectedIndex() != 0) {
                    playerOptions.clear();
                    try {
                        playerOptions.addAll(ConfigFileService.getGameConfig(newValue).getPlayers().keySet());
                    } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                        e.printStackTrace();
                    }
                    startingPlayer.getSelectionModel().select(0);
                    startingPlayerBox.setVisible(true);
                }
            }
        });
    }

    public void startGame() throws IOException {
        //defualt select on 0
        ChessBoardControl chessBoardControl = null;

        if (configSelection.getSelectionModel().getSelectedIndex() != 0) {
            try {
                String[] players = new String[playerOptions.size()];
                players[0] = startingPlayer.getSelectionModel().getSelectedItem();
                players[1] = playerOptions.get(1 - startingPlayer.getSelectionModel().getSelectedIndex());

                GameConfig config = ConfigFileService.getGameConfig(configSelection.getSelectionModel().getSelectedItem());

                PiecePositions[] positions = new PiecePositions[playerOptions.size()];
                for (int i = 0; i < players.length; i++) {
                    positions[i] = config.getPlayers().get(players[i]).getStartingPositions();
                }

                positions[0].setColor(PlayerColor.WHITE);
                positions[1].setColor(PlayerColor.BLACK);

                chessBoardControl = new ChessBoardControl(config, players, positions);
            } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            chessBoardControl = new ChessBoardControl();
        }

        mainWindow.setNewBody(chessBoardControl);
        stage.close();
    }

    public void setMainWindow(GameModeSelectionController gameModeSelectionController) {
        mainWindow = gameModeSelectionController;
    }

    @FXML
    private void btnStartGameClick(MouseEvent event) throws IOException {
        startGame();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void btnCancelClick(MouseEvent mouseEvent) {
        stage.close();
    }
}

