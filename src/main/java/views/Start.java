package views;

import Utils.ViewLoader;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableView;
import javafx.scene.layout.*;

import java.io.IOException;

public class Start extends AnchorPane {

    public Start(){
        ViewLoader.load(this);
    }

}
