package ch.zhaw.it.pm2.taskhunter.mvc.views;

import ch.zhaw.it.pm2.taskhunter.mvc.controllers.GuiController;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.services.gui.GuiHandler;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import ch.zhaw.it.pm2.taskhunter.utility.JsonHelper;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.math.BigDecimal;

public class GuiView extends Application {

    private FileIO fileIo = new FileIO();
    private GenericApi userApi = new GenericApi(fileIo, "res/users");
    private GenericApi taskApi = new GenericApi(fileIo, "res/taks");
    private GenericApi projectApi = new GenericApi(fileIo, "res/project");
    private GenericApi organizationApi = new GenericApi(fileIo, "res/organizations");
    //TODO: Initialize ServiceHandlers here!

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

            GuiController guiController = loader.getController();

            GuiHandler.setController(guiController);

            stage.setScene(scene);
            stage.setFullScreen(false);
            stage.setMinWidth(1200);
            stage.setMaxWidth(1200);
            stage.setMinHeight(720);
            stage.setMaxHeight(720);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
