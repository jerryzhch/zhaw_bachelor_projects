package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.App;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.player.Player;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Popup;

import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controller to do Dynamic Mode Configuration
 *
 * @author nitscman
 */
public class GameConfiguratorController extends GridPane {
    private final Logger LOGGER = Logger.getLogger(GameConfiguratorController.class.getName());
    private final ObservableList<String> configOptions = FXCollections.observableArrayList();
    private final ObservableList<String> playerOptions = FXCollections.observableArrayList();
    @FXML
    public HBox playerBox;
    @FXML
    public HBox pieceBox;
    @FXML
    public ComboBox<String> selectConfig;
    @FXML
    public ComboBox<String> playerSelect;
    @FXML
    public CheckBox differentPlayer;
    @FXML
    public GridPane pieceTable;
    @FXML
    public Button delete;
    @FXML
    public Button btnSave;
    @FXML
    public Button btnPiecePosition;

    private GameConfig config;
    private Player playerConfig;
    private AnchorPane cssBody;

    public void initialize() throws ServiceNotInitializedException {
        differentPlayer.selectedProperty().addListener((observable, oldValue, newValue) -> playerSelect.setVisible(!newValue));
        playerSelect.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                this.playerConfig = this.config.getPlayers().get(newValue);
                reloadPieceTable();
            }
        });
        selectConfig.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                try {
                    this.config = ConfigFileService.getGameConfig(newValue);
                    this.delete.setVisible(true);
                    this.btnPiecePosition.setVisible(true);
                    this.btnSave.setVisible(true);
                    this.playerBox.setVisible(true);
                    this.pieceBox.setVisible(true);
                    reloadPlayerConfig();
                } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                    LOGGER.log(Level.SEVERE, e.getMessage());
                }
            } else {
                this.delete.setVisible(false);
                this.playerBox.setVisible(false);
                this.btnPiecePosition.setVisible(false);
                this.btnSave.setVisible(false);
                this.pieceBox.setVisible(false);
            }
        });
        reloadConfigs();
    }

    @FXML
    public void createNewConfig(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.NewConfigDialog.getPath()));
        Parent root1 = fxmlLoader.load();
        ((NewConfigDialogController) fxmlLoader.getController()).setMainWindow(this);
        Popup popup = new Popup();
        ((NewConfigDialogController) fxmlLoader.getController()).setPopUp(popup);
        popup.getContent().add(root1);
        cssBody.setDisable(true);
        popup.show(delete.getScene().getWindow());
        popup.getScene().setOnKeyPressed(Event::consume);
    }

    public void saveConfig(MouseEvent mouseEvent) throws ServiceNotInitializedException, IOException {
        if (config != null) {
            if (differentPlayer.isSelected()) {
                LOGGER.log(Level.INFO, "Overriding Player2 Conf with Player1 Conf");
                Player p1 = config.getPlayers().get(playerOptions.get(0));
                Player p2 = config.getPlayers().get(playerOptions.get(1));
                p2.setPieceConfigs(p1.getPieceConfigs());
                p2.setStartingPosition(p1.getStartingPositions());
            }
            ConfigFileService.saveGameConfig(config.getConfigName(), config);
        }
    }

    public void reloadConfigs() throws ServiceNotInitializedException {
        Map<String, GameConfig> configs = ConfigFileService.getGameConfigs();
        configOptions.clear();
        configOptions.addAll(configs.keySet());
        selectConfig.setItems(configOptions);
        selectConfig.getSelectionModel().select(0);
    }

    public void changeStartingPositions(MouseEvent mouseEvent) {
        if (this.config != null) {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.PiecePositionDialog.getPath()));
            Parent root1 = null;
            try {
                root1 = fxmlLoader.load();
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, e.getMessage());
            }
            ((PiecePositionDialogController) fxmlLoader.getController()).setMainWindow(this);
            ((PiecePositionDialogController) fxmlLoader.getController()).setPlayer(this.playerConfig);

            Popup popup = new Popup();
            ((PiecePositionDialogController) fxmlLoader.getController()).setPopUp(popup);
            popup.getContent().add(root1);
            cssBody.setDisable(true);
            popup.show(delete.getScene().getWindow());
            popup.getScene().setOnKeyPressed(Event::consume);
        }
    }

    public void deleteConfig(MouseEvent mouseEvent) throws ServiceNotInitializedException {
        ConfigFileService.deleteGameConfig(this.selectConfig.getSelectionModel().getSelectedItem());
        reloadConfigs();
    }

    public void setBody(AnchorPane cssBody) {
        this.cssBody = cssBody;
    }

    public void enableBody() {
        cssBody.setDisable(false);
    }

    private GridPane createRowFromPiece(PieceConfigModel pieceConfig) {
        GridPane row = new GridPane();
        row.getColumnConstraints().addAll(pieceTable.getColumnConstraints());
        row.setMinWidth(pieceTable.getMinWidth());
        row.getStyleClass().add("row");

        Label pieceName = new Label(pieceConfig.getPieceName());
        row.addColumn(0, pieceName);

        CheckBox promotable = new CheckBox();
        promotable.selectedProperty().addListener((observable, oldValue, newValue) -> pieceConfig.getSkills().setPromotable(newValue));
        promotable.setSelected(pieceConfig.getSkills().isPromotable());
        row.addColumn(1, promotable);


        CheckBox enPassant = new CheckBox();
        enPassant.selectedProperty().addListener((observable, oldValue, newValue) -> pieceConfig.getSkills().setEnPassant(newValue));
        enPassant.setSelected(pieceConfig.getSkills().canCaptureEnPassant());
        row.addColumn(2, enPassant);


        CheckBox collision = new CheckBox();
        collision.selectedProperty().addListener((observable, oldValue, newValue) -> pieceConfig.getSkills().setIgnoresCollision(newValue));
        collision.setSelected(pieceConfig.getSkills().ignoreCollision());
        row.addColumn(3, collision);

        CheckBox castle = new CheckBox();
        enPassant.selectedProperty().addListener((observable, oldValue, newValue) -> pieceConfig.getSkills().setCanCastle(newValue));
        castle.setSelected(pieceConfig.getSkills().canCastle());
        row.addColumn(4, castle);

        Button editPiece = new Button("edit");
        editPiece.addEventHandler(MouseEvent.MOUSE_CLICKED, (e) -> openMoveConfigDialog(pieceConfig));
        row.addColumn(5, editPiece);

        return row;
    }

    private void openMoveConfigDialog(PieceConfigModel pieceConfig) {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.MoveAdjustmentDialog.getPath()));
        Parent root1 = null;
        try {
            root1 = fxmlLoader.load();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setMainWindow(this);
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setPieceConfig(pieceConfig);

        Popup popup = new Popup();
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setPopUp(popup);
        popup.getContent().add(root1);
        cssBody.setDisable(true);
        popup.show(delete.getScene().getWindow());
        popup.getScene().setOnKeyPressed(Event::consume);
    }

    private GridPane getHeaderRow() {
        GridPane row = new GridPane();
        row.getStyleClass().add("header");
        row.getColumnConstraints().addAll(pieceTable.getColumnConstraints());
        row.setMinWidth(pieceTable.getMinWidth());

        row.addColumn(0, new Label("PieceType"));
        row.addColumn(1, new Label("is Promotable"));
        row.addColumn(2, new Label("can EnPassant"));
        row.addColumn(3, new Label("ignores Collision"));
        row.addColumn(4, new Label("can Castle"));

        return row;
    }

    private void reloadPlayerConfig() throws ServiceNotInitializedException, GameConfigNotFoundException {
        playerOptions.clear();
        playerOptions.addAll(config.getPlayers().keySet());
        playerSelect.setItems(playerOptions);
        playerSelect.getSelectionModel().select(0);
    }

    private void reloadPieceTable() {
        pieceTable.getChildren().removeAll(pieceTable.getChildren());
        pieceTable.addRow(0, getHeaderRow());
        this.playerConfig.getPieceConfigs().forEach((key, piece) -> pieceTable.addRow(pieceTable.getRowCount(), createRowFromPiece(piece)));
    }
}
