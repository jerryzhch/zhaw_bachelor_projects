package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.protocol.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.NetworkHandler;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.WindowEvent;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static ch.zhaw.pm2.multichat.protocol.ConnectionHandler.State.*;

/**
 * author: agboojer (Agboola, Jeremiah)
 *
 * ChatWindowController implements the Controller property of the Chat logic within the MVC-Pattern and send data
 * updates to the ChatModel (Model) after receiving actions from the ClientUI (View)
 */

public class ChatWindowController {
    private static final Logger LOGGER = Logger.getLogger(ChatWindowController.class.getCanonicalName());
    private final Pattern messagePattern = Pattern.compile("^(?:@(\\w*))?\\s*(.*)$");
    private ClientConnectionHandler connectionHandler;
    private Thread connectionThread;
    private ChatModel model;
    private String EMPTY_MESSAGE = "";

    private WindowCloseHandler windowCloseHandler = new WindowCloseHandler();

    @FXML
    private Pane rootPane;
    @FXML
    private Button connectButton;
    @FXML
    private Button sendButton;
    @FXML
    private TextArea messageArea;
    @FXML
    private TextField messageField;
    @FXML
    private TextField serverAddressField;
    @FXML
    private TextField serverPortField;
    @FXML
    private TextField userNameField;

    class WindowCloseHandler implements EventHandler<WindowEvent> {
        public void handle(WindowEvent event) {
            applicationClose();
        }

    }

    public ChatWindowController() {
        LOGGER.setLevel(Level.ALL);
        // Initialize LogManager: must only be done once at application startup
        try {
            InputStream config = ChatWindowController.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
    }

    public void initializeModel(ChatModel model) {
        this.model = model;
        setFxmlBindings();
    }

    private void setFxmlBindings() {
        connectButton.textProperty().bind(model.connectButtonTextProperty());
        messageArea.textProperty().bind(model.chatHistoryProperty());
        messageField.textProperty().bindBidirectional(model.messageProperty());
        sendButton.disableProperty().bind(model.isConnectedProperty().not());
        serverAddressField.textProperty().bindBidirectional(model.serverAddressProperty());
        serverPortField.textProperty().bindBidirectional(model.serverPortProperty());
        userNameField.textProperty().bindBidirectional(model.userNameProperty());
    }

    @FXML
    public void initialize() {
        model.setServerAddress(NetworkHandler.DEFAULT_ADDRESS.getCanonicalHostName());
        model.setServerPort(String.valueOf(NetworkHandler.DEFAULT_PORT));
        stateChanged(NEW);
    }

    public void stateChanged(ConnectionHandler.State newState) {
        // update UI (need to be run in UI thread: see Platform.runLater())
        Platform.runLater(() -> {
            model.setConnectButtonText((newState == CONNECTED || newState == CONFIRM_DISCONNECT) ? "Disconnect" : "Connect");
        });
        if (newState == CONNECTED) model.setIsConnected(true);
        if (newState == DISCONNECTED) {
            model.setIsConnected(false);
            terminateConnectionHandler();
        }
    }

    public void setUserName(String userName) {
        Platform.runLater(() -> model.setUserName(userName));
    }

    public void setServerAddress(String serverAddress) {
        Platform.runLater(() -> model.setServerAddress(serverAddress));
    }

    public void setServerPort(int serverPort) {
        Platform.runLater(() -> model.setServerPort(Integer.toString(serverPort)));
    }

    public void writeError(String message) {
        model.setMessage(String.format("[ERROR] %s\n", message));
    }

    public void writeInfo(String message) {
        model.addNewMessage(String.format("[INFO] %s\n", message));
    }

    public void writeMessage(String sender, String receiver, String payload) {
        model.addNewMessage(String.format("[%s -> %s] %s\n", sender, receiver, payload));
    }

    private void applicationClose() {
        connectionHandler.setState(DISCONNECTED);
        disconnect();
    }

    @FXML
    private void toggleConnection() {
        if (connectionHandler == null || connectionHandler.getConnectionState() != CONNECTED) {
            try {
                startConnectionHandler();
                connectionHandler.connect();
            } catch (ChatProtocolException | IOException e) {
                writeError(e.getMessage());
            }
        } else {
            disconnect();
        }
    }

    private void disconnect() {
        if (connectionHandler == null) {
            writeError("No connection handler");
            return;
        }
        try {
            connectionHandler.disconnect();
        } catch (ChatProtocolException e) {
            writeError(e.getMessage());
        }
    }

    @FXML
    private void message() {
        // TODO: "no empty messages" check
        if (connectionHandler == null) {
            writeError("No connection handler");
            return;
        }
        String messageString = model.getMessage().strip();
        model.setMessage(EMPTY_MESSAGE);
        Matcher matcher = messagePattern.matcher(messageString);
        if (matcher.find()) {
            String receiver = matcher.group(1);
            String message = matcher.group(2);
            if (receiver == null || receiver.isBlank()) receiver = ClientConnectionHandler.USER_ALL;
            try {
                connectionHandler.message(receiver, message);
            } catch (ChatProtocolException e) {
                writeError(e.getMessage());
            }
        } else {
            writeError("Not a valid message format.");
        }
    }

    private void startConnectionHandler() throws IOException {
        String userName = model.getUserName();
        String serverAddress = model.getServerAddress();
        int serverPort = Integer.parseInt(model.getServerPort());
        connectionHandler = new ClientConnectionHandler(
                NetworkHandler.openConnection(serverAddress, serverPort), userName,
                this);
        connectionThread = new Thread(connectionHandler);
        connectionThread.start();
        // register window close handler
        rootPane.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowCloseHandler);
    }

    private void terminateConnectionHandler() {
        // unregister window close handler
        rootPane.getScene().getWindow().removeEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowCloseHandler);
        if (connectionHandler != null) {
            connectionHandler.stopReceiving();
            connectionHandler = null;
        }
    }
}
