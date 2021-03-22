import controller.ChessGameController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import views.DynamicModeController;

import java.io.IOException;


public class Main extends Application {

    private Stage primaryStage;
    /**
     * The start method of the java FX Application
     * @param primaryStage the stage of the javafx application
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        mainWindow();
    }

    private void mainWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("DynamicMode.fxml"));
            Pane rootPane = loader.load();
            //Creating a Scene by passing the group object, height and width
            Scene scene = new Scene(rootPane,800,800);
            //Setting the title to Stage.
            primaryStage.setTitle("Chess Ultimate");

            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(800);

            scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

            ChessGameController chess = new ChessGameController();
            try {
                chess.showBoard(new GridPane());
            } catch (IOException e) {
                e.printStackTrace();
            }

            DynamicModeController controller = loader.getController();
            controller.InitializeDefault(scene);
            //Displaying the contents of the stage
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Entry point of the application
     * @param args the start arguments of the program
     */
    public static void main(String[] args) {
        launch(args);
    }
}
