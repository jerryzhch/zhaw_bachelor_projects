import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import views.ChessBoardUiComponent;

public class Main extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane pane = new GridPane();
        pane.setPrefWidth(800);
        pane.setPrefHeight(800);

        ChessBoardUiComponent boardUiComponent = new ChessBoardUiComponent();
        boardUiComponent.prefWidthProperty().bind(pane.widthProperty());
        boardUiComponent.prefHeightProperty().bind(pane.heightProperty());
        pane.add(boardUiComponent,0,0);

        Scene scene = new Scene(pane);
        primaryStage.setTitle("Chess Ultimate");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
