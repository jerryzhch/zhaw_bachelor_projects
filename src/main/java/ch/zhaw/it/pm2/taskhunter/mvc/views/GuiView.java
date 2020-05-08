package ch.zhaw.it.pm2.taskhunter.mvc.views;

import ch.zhaw.it.pm2.taskhunter.App;
import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class GuiView extends Application {

    public static void run(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        mainWindow(primaryStage);
    }

    private void mainWindow(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("TaskHunterView.fxml"));
            Pane rootPane = loader.load();
            Scene scene = new Scene(rootPane);
            GuiController controller = loader.<GuiController>getController();
            GuiHandler.setController(controller);

            stage.setScene(scene);
            stage.show();
            stage.setFullScreen(false);
            stage.setMinWidth(1200);
            stage.setMaxWidth(1200);
            stage.setMinHeight(720);
            stage.setMaxHeight(720);
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
