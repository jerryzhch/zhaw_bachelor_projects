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

import java.io.File;
import java.math.BigDecimal;

public class GuiView extends Application {

    public static void run(String[] args) {
        launch(args);
    }

    private JsonHelper jsonHelper = new JsonHelper();
    private FileIO fileIO = new FileIO();
    private GenericApi userApi = new GenericApi(fileIO,jsonHelper,"res/users");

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

            //TODO: This is just an example and has to be removed later
            String jsonStringified = userApi.get(new BigDecimal(1));
            System.out.println(jsonStringified);
            UserModel userModel = jsonHelper.parseExampleUserJson(jsonStringified);
            System.out.println(userModel);
            GuiHandler.setController(guiController);
            GuiHandler.setUserModel(userModel);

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
