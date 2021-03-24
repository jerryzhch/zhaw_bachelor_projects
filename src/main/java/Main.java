import controller.ChessGameController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import views.Bs;
import views.ChessBoardUiComponent;

import java.io.IOException;

public class Main extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("Chess Ultimate");

        GridPane pane = new GridPane();
        pane.setPrefWidth(800);
        pane.setPrefHeight(800);

        Scene scene = new Scene(pane);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("Bs.fxml"));
        AnchorPane bs = loader.load();
        pane.add(bs,0,0);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
