package ch.zhaw.pm3.checkmates;

import ch.zhaw.pm3.checkmates.enums.ViewType;
import ch.zhaw.pm3.checkmates.mvc.controllers.GameModeSelectionController;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;


//TODO: refactor this so that everything dealing with View/GUI is a separate class and
// this App class only has a on-liner start method.
// TODO: reference image sources

/**
 * the main class of the application
 */
public class App extends Application {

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

            //Creating a Scene by passing the group object, height and width
            Scene scene = new Scene(gameModeViewLoader.getRoot(), 1125, 790);
            //Setting the title to Stage.
            primaryStage.setTitle("Chess Ultimate");
            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);

            scene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().getResource("css/Style.css")).toExternalForm());
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getClassLoader().getResource("css/ChessBoard.css")).toExternalForm());

            //Displaying the contents of the stage
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
