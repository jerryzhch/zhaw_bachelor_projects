package ch.zhaw.pm3.checkmates.fxcontrollers;

import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.properties.DirectionAndRange;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.util.Callback;

import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.ResourceBundle;

public class DynamicModeController implements Initializable {

    @FXML
    private VBox VBoxDynamicMode;

    @FXML
    private TextArea instructionTextDynamicMode;

    @FXML
    private TableView<PieceConfigModel> tblViewPieces;

    @FXML
    private TableView<DirectionAndRange> tblViewMovements;

    @FXML
    private TableView<DirectionAndRange> tblViewAttackables;

    @FXML
    private TableColumn tblColumnPiecesCollisionless;

    @FXML
    private TableColumn tblColumnPiecesName;

    @FXML
    private TableColumn<PieceConfigModel, Integer> tblColumnMovements;

    @FXML
    private TableColumn<PieceConfigModel, Integer> tblColumnsAttackables;

    @FXML
    private ContextMenu ctxtMenuPiece;

    @FXML
    private MenuItem ctxtMenuItemMovements;

    @FXML
    private MenuItem ctxtMenuItemOptions;

    @FXML
    private MenuItem ctxtMenuItemAddMovement;

    @FXML
    private MenuItem ctxtMenuItemEditMovement;

    @FXML
    private MenuItem ctxtMenuItemDeleteMovement;

    @FXML
    private MenuItem ctxtMenuItemAddAttackable;

    @FXML
    private Tab tabPiece;

    @FXML
    private Tab tabOptions;

    @FXML
    private CheckBox chkOverPieces;

    @FXML
    private ComboBox<GameConfig> cmbBoxConfigs;


    private final Map<String,GameConfig> availableConfigs;
    /**
     * The Constructor for the Dynamic Mode Controller
     * @throws ServiceNotInitializedException
     */
    public DynamicModeController() throws ServiceNotInitializedException {
        ConfigFileService.defaultInitialize();
        availableConfigs = ConfigFileService.getGameConfigs();
    }
    /**
     * public initialize method gets immediately called via Framework (IOC) after the construction of the class
     * the injected properties via FXML annotations are during this time already initialized
     * @param location
     * @param resources
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initialize_cmbBoxConfigs();
        initialize_tblViewPieces();
        initialize_tblViewMovementsAttackables();
    }

    private void  initialize_cmbBoxConfigs(){
        ObservableList<GameConfig> observableConfigs = FXCollections.observableList(new ArrayList<>(availableConfigs.values()));
        cmbBoxConfigs.setItems(observableConfigs);
        cmbBoxConfigs.setPlaceholder(new Label("add an item first"));
        Callback<ListView<GameConfig>, ListCell<GameConfig>> factory = lv -> new ListCell<GameConfig>() {
            @Override
            protected void updateItem(GameConfig item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item.getConfigName());
            }
        };
        cmbBoxConfigs.setCellFactory(factory);
        cmbBoxConfigs.getSelectionModel().selectFirst();
    }

    private void initialize_tblViewPieces()  {
        GameConfig gameConfig = cmbBoxConfigs.getSelectionModel().getSelectedItem();
        if (gameConfig != null){
           /* ObservableList<PieceConfigModel> observablePiecesList = FXCollections.observableList(new ArrayList<>(gameConfig.getWhiteConfig().values()));
            tblViewPieces.setItems(observablePiecesList);*/
        }
        tblViewPieces.setPlaceholder(new Label("No rows to display"));
        tblColumnPiecesName.setCellValueFactory(new PropertyValueFactory<>("pieceName"));
    }

    private void initialize_tblViewMovementsAttackables(){
        tblViewPieces.getSelectionModel().selectFirst();
        PieceConfigModel pieceConfigModel = tblViewPieces.getSelectionModel().getSelectedItem();
        if (pieceConfigModel != null ){
            tblViewMovements.setItems(FXCollections.observableList(pieceConfigModel.getMovementProperties().getDirectionsAndRanges()));
            tblViewAttackables.setItems(FXCollections.observableList(pieceConfigModel.getAttackProperties().getDirectionsAndRanges()));
        }
        tblViewMovements.setPlaceholder(new Label("No rows to display"));
        tblViewAttackables.setPlaceholder(new Label("No rows to display"));
    }

    @FXML
    private void OntblViewAttackables_ContextMenuRequested(ContextMenuEvent event) {

    }

    @FXML
    private void OntblViewAttackables_KeyPressed(KeyEvent event) {

    }

    @FXML
    private void OntblViewAttackables_MouseClicked(MouseEvent event) {

    }

    @FXML
    private void OntblViewMovements_KontextMenuRequested(ContextMenuEvent event) {

    }

    @FXML
    private void OntblViewMovements_MouseClicked(MouseEvent event) {

    }

    @FXML
    private void OntblViewMovements_MovementsPressed(KeyEvent event) {

    }

    @FXML
    private void OntblViewPieces_ContextMenuRequested(ContextMenuEvent event) {

    }

    @FXML
    private void OntblViewPieces_MouseClicked(MouseEvent event) {

    }

    @FXML
    void OnButtonAddConfig_Clicked(MouseEvent event) {

    }

    @FXML
    void OnButtonRemoveConfig_Clicked(MouseEvent event) {

    }
}
