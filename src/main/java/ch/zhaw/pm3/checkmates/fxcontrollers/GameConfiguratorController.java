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
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.Map;


public class GameConfiguratorController extends GridPane {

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

    private ObservableList<String> configOptions = FXCollections.observableArrayList();
    private ObservableList<String> playerOptions = FXCollections.observableArrayList();
    private Map<String, GameConfig> configs;
    private GameConfig config;
    private Player playerConfig;

    @FXML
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
                    reloadPlayerConfig();
                } catch (ServiceNotInitializedException | GameConfigNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                this.delete.setVisible(false);
            }
        });
        reloadConfigs();
    }

    private void reloadPlayerConfig() throws ServiceNotInitializedException, GameConfigNotFoundException {
        playerOptions.clear();
        playerOptions.addAll(config.getPlayers().keySet());
        playerSelect.setItems(playerOptions);
        playerSelect.getSelectionModel().select(0);
    }

    @FXML
    public void createNewConfig(MouseEvent mouseEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.NewConfigDialog.getPath()));
        Parent root1 = fxmlLoader.load();
        ((NewConfigDialogController) fxmlLoader.getController()).setMainWindow(this);

        Scene secondScene = new Scene(root1, 600, 600);
        Stage newWindow = new Stage();
        ((NewConfigDialogController) fxmlLoader.getController()).setStage(newWindow);

        newWindow.initStyle(StageStyle.UNDECORATED);
        newWindow.initModality(Modality.APPLICATION_MODAL);

        newWindow.setTitle("New Config Dialog");
        newWindow.setScene(secondScene);

        newWindow.setX(200);
        newWindow.setY(100);

        newWindow.show();
    }

    public void saveConfig(MouseEvent mouseEvent) throws ServiceNotInitializedException, IOException {
        if (differentPlayer.isSelected()) {
            Player p1 = config.getPlayers().get(playerOptions.get(0));
            Player p2 = config.getPlayers().get(playerOptions.get(1));
            p2.setPieceConfigs(p1.getPieceConfigs());
            p2.setStartingPosition(p1.getStartingPositions());
        }
        ConfigFileService.saveGameConfig(config.getConfigName(), config);
    }

    //TODO delete on Back -> Service
    //TODO service
    //TODO throws error when config is changed
    public void reloadConfigs() throws ServiceNotInitializedException {
        configs = ConfigFileService.getGameConfigs();
        configOptions.clear();
        configOptions.addAll(configs.keySet());
        selectConfig.setItems(configOptions);
        selectConfig.getSelectionModel().select(0);
    }

    public void reloadPieceTable() {
        pieceTable.getChildren().removeAll(pieceTable.getChildren());
        pieceTable.addRow(0, getHeaderRow());
        this.playerConfig.getPieceConfigs().forEach((key, piece) -> pieceTable.addRow(pieceTable.getRowCount(), createRowFromPiece(piece)));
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
            e.printStackTrace();
        }
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setMainWindow(this);
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setPieceConfig(pieceConfig);

        Scene secondScene = new Scene(root1, 600, 600);
        Stage newWindow = new Stage();
        ((MoveAdjustmentDialogController) fxmlLoader.getController()).setStage(newWindow);

        newWindow.initStyle(StageStyle.UNDECORATED);
        newWindow.initModality(Modality.APPLICATION_MODAL);

        newWindow.setScene(secondScene);

        newWindow.setX(200);
        newWindow.setY(100);

        newWindow.show();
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

    public void changeStartingPositions(MouseEvent mouseEvent) {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getClassLoader().getResource(ViewType.PiecePositionDialog.getPath()));
        Parent root1 = null;
        try {
            root1 = fxmlLoader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
        ((PiecePositionDialogController) fxmlLoader.getController()).setMainWindow(this);
        ((PiecePositionDialogController) fxmlLoader.getController()).setPlayer(this.playerConfig);

        Scene secondScene = new Scene(root1, 600, 600);
        Stage newWindow = new Stage();
        ((PiecePositionDialogController) fxmlLoader.getController()).setStage(newWindow);

        newWindow.initStyle(StageStyle.UNDECORATED);
        newWindow.initModality(Modality.APPLICATION_MODAL);

        newWindow.setScene(secondScene);

        newWindow.setX(200);
        newWindow.setY(100);

        newWindow.show();

    }

    public void deleteConfig(MouseEvent mouseEvent) throws ServiceNotInitializedException {
        ConfigFileService.deleteGameConfig(this.selectConfig.getSelectionModel().getSelectedItem());
        reloadConfigs();
    }
}
