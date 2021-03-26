package ch.zhaw.pm3.checkmates.mvc.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;


public class DynamicModeController {

    @FXML
    private VBox VBoxWrapper;

    @FXML
    private MenuBar MenuBar;

    @FXML
    private Menu MenuFile;

    @FXML
    private Menu MenuEdit;

    @FXML
    private Menu MenuHelp;

    @FXML
    private HBox HBoxBodyWrapper;

    @FXML
    private VBox VBoxLeft;

    @FXML
    private TableView<?> TableViewPieces;

    @FXML
    private Pane PaneMid;

    @FXML
    private GridPane GridPaneRight;

}
