import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import ui.DynamicModeController;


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
            Scene scene = new Scene(rootPane,700,500);
            //Setting the title to Stage.
            primaryStage.setTitle("Chess Ultimate");

            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(700);
            primaryStage.setMinHeight(500);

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
