import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import views.StartController;


public class Main extends Application {

    private Stage primaryStage;

    /**
     * Entry point of the application
     * @param args the start arguments of the program
     */
    public static void main(String[] args) {
        launch(args);
    }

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
            StartController startController = new StartController();
            //Creating a Scene by passing the group object, height and width
            Scene scene = new Scene(startController,1125,790);
            //Setting the title to Stage.
            primaryStage.setTitle("Chess Ultimate");
            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);

            scene.getStylesheets().add(getClass().getResource("css/Style.css").toExternalForm());

            //Displaying the contents of the stage
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
