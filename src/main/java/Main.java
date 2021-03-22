import controller.ChessGameController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import views.ChessBoardUiComponent;

public class Main extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Chess Ultimate");

        GridPane pane = new GridPane();
        pane.setPrefWidth(800);
        pane.setPrefHeight(800);

        Scene scene = new Scene(pane);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        ChessGameController chess = new ChessGameController();
        chess.showBoard(pane);

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
