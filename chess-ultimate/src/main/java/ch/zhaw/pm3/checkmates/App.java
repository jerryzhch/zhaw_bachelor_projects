package ch.zhaw.pm3.checkmates;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.fxcontrollers.GameModeSelectionController;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * the main class of the application
 *
 * @author acharsaf
 */
public class App extends Application {
    private final Logger LOGGER = Logger.getLogger(App.class.getName());
    private Stage primaryStage;

    /**
     * Entry point of the application
     *
     * @param args the start arguments of the program
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * The start method of the java FX Application
     *
     * @param primaryStage the stage of the javafx application
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        mainWindow();
    }

    private void mainWindow() {
        try {
            ViewLoader<GameModeSelectionController> gameModeViewLoader = new ViewLoader<>(ViewType.GameModeSelection.getPath());
            ConfigFileService.defaultInitialize();
            //Creating a Scene by passing the group object, height and width
            Scene scene = new Scene(gameModeViewLoader.getRoot(), 800, 850);
            //Setting the title to Stage.
            primaryStage.getIcons().add(new Image(Objects.requireNonNull(getClass().getClassLoader().getResource("img/pawn_icon.png")).toExternalForm()));
            primaryStage.setTitle("Chess Ultimate");
            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);

            scene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().getResource("css/Style.css")).toExternalForm());
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().getResource("css/ChessBoard.css")).toExternalForm());

            //Displaying the contents of the stage
            primaryStage.show();
            primaryStage.setOnCloseRequest(we -> LOGGER.log(Level.INFO, "Closing Chess Ultimate"));
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }
    }
}
