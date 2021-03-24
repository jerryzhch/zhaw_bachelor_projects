package views;

import Utils.ViewLoader;
import javafx.beans.InvalidationListener;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableView;
import javafx.scene.layout.*;

import java.io.IOException;

public class DynamicMode extends AnchorPane {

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

    public DynamicMode() throws IOException {
        ViewLoader.load(this);
    }
    public void InitializeDefault(Scene scene){
        VBoxWrapper.prefWidthProperty().bind(scene.widthProperty());
        VBoxWrapper.prefHeightProperty().bind(scene.heightProperty());
        GridPaneRight.prefWidthProperty().bind(new SimpleDoubleProperty(5000.0));
    }
}
