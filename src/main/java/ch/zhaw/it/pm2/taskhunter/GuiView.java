package ch.zhaw.it.pm2.taskhunter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class GuiView extends Application {

	private Stage primaryStage;
	

    public static void run(String[] args) {
        launch(args);
    }

    @Override
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		mainWindow();
	}

	private void mainWindow() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("TaskHunterView.fxml"));
			Pane rootPane = loader.load();
			GuiController controller = 	loader.<GuiController>getController();
			GuiHandler.setController(controller);
			
			Scene scene = new Scene(rootPane);
			primaryStage.setScene(scene);
			primaryStage.show();

		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
