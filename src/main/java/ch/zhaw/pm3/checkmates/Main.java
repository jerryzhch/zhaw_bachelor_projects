package ch.zhaw.pm3.checkmates;

import ch.zhaw.pm3.checkmates.controls.ChessBoardControl;
import ch.zhaw.pm3.checkmates.game.ChessGameService;
import ch.zhaw.pm3.checkmates.mvc.models.ChessBoard;
import ch.zhaw.pm3.checkmates.utils.ViewLoader;
import ch.zhaw.pm3.checkmates.mvc.controllers.DynamicModeController;
import ch.zhaw.pm3.checkmates.mvc.controllers.GameModeSelectionController;
import ch.zhaw.pm3.checkmates.enums.ViewType;
import javafx.application.Application;

import javafx.scene.Scene;
import javafx.stage.Stage;



/**
 * the main class of the application
 */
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
            ViewLoader<GameModeSelectionController> gameModeViewLoader = new ViewLoader(ViewType.GameModeSelection.getPath());
            //Creating a Scene by passing the group object, height and width
            Scene scene = new Scene(gameModeViewLoader.getRoot(),1125,790);
            //Setting the title to Stage.
            primaryStage.setTitle("Chess Ultimate");
            //Adding the scene to Stage
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);

            scene.getStylesheets().add(getClass().getClassLoader().getResource("css/Style.css").toExternalForm());
            scene.getStylesheets().add(getClass().getClassLoader().getResource("css/ChessBoard.css").toExternalForm());
            //Displaying the contents of the stage
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
