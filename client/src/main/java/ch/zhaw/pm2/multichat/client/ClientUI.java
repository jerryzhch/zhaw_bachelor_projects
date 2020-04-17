package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.client.controller.ChatWindowController;
import ch.zhaw.pm2.multichat.client.model.ChatModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * The ClientUI class is responsible to generate the chat window and initiate the chat model- and controller of the client application
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ClientUI extends Application {

    /**
     * {@inheritDoc}
     */
    @Override
    public void start(Stage primaryStage) {
        chatWindow(primaryStage);
    }

    /**
     * Initiates a chat window
     *
     * @param primaryStage is the primary stage of the application
     */
    private void chatWindow(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ChatWindow.fxml"));
            Pane rootPane = loader.load();

            // fill in scene and stage setup
            Scene scene = new Scene(rootPane);
            ChatWindowController controller = loader.getController();
            ChatModel model = new ChatModel();
            controller.initializeModel(model);

            // configure and show stage
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(250);
            primaryStage.setTitle("Multichat Client");
            primaryStage.show();
        } catch (Exception e) {
            System.err.println("Error starting up UI" + e.getMessage());
        }
    }
}
