package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.protocol.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.NetworkHandler;
import ch.zhaw.pm2.multichat.protocol.observerpattern.HandlerSubject;
import ch.zhaw.pm2.multichat.protocol.observerpattern.Observer;
import ch.zhaw.pm2.multichat.protocol.observerpattern.StateSubject;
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
 * ChatWindowController implements the Controller property of the Chat logic within the MVC-Pattern and sends data
 * updates to the ChatModel (Model) after receiving actions from the ClientUI (View)
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ChatWindowController implements Observer {
    private static final Logger LOGGER = Logger.getLogger(ChatWindowController.class.getCanonicalName());
    private final Pattern messagePattern = Pattern.compile("^(?:@(\\w*))?\\s*(.*)$");
    private ClientConnectionHandler connectionHandler;
    private ChatModel model;

    private WindowCloseHandler windowCloseHandler = new WindowCloseHandler();

    private HandlerSubject handlerSubject = new HandlerSubject();
    private StateSubject stateSubject = new StateSubject();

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

    /**
     * EventListener for chat window
     */
    class WindowCloseHandler implements EventHandler<WindowEvent> {
        public void handle(WindowEvent event) {
            applicationClose();
        }

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateHandler(String type, String message, String sender, String receiver) {
        if (type.equals("CONFIRM")) {
            writeInfo(message);
        } else if (type.equals("DISCONNECTED")) {
            writeInfo(message);
        } else if (type.equals("MESSAGE")) {
            writeMessage(sender, receiver, message);
        } else if (type.equals("ERROR")) {
            writeError(message);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateState(ConnectionHandler.State newState) {
        stateChanged(newState);
    }

    /**
     * Creates an instance of ChatWindowController, initiates the observers and the logger
     */
    public ChatWindowController() {
        handlerSubject.registerObserver(this);
        stateSubject.registerObserver(this);
        LOGGER.setLevel(Level.ALL);
        // Initialize LogManager: must only be done once at application startup
        try {
            InputStream config = ChatWindowController.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
    }

    /**
     * Defines the data model
     *
     * @param model The {@link ChatModel} object instance
     */
    public void initializeModel(ChatModel model) {
        this.model = model;
        setFxmlBindings();
    }

    /**
     * Sets the bindings for the JavaFX UI fields
     */
    private void setFxmlBindings() {
        connectButton.textProperty().bind(model.connectButtonTextProperty());
        messageArea.textProperty().bind(model.chatHistoryProperty());
        messageField.textProperty().bindBidirectional(model.messageProperty());
        sendButton.disableProperty().bind(model.isConnectedProperty().not());
        serverAddressField.textProperty().bindBidirectional(model.serverAddressProperty());
        serverPortField.textProperty().bindBidirectional(model.serverPortProperty());
        userNameField.textProperty().bindBidirectional(model.userNameProperty());
    }

    /**
     * Sets the state of the JavaFX UI to NEW
     */
    @FXML
    public void initialize() {
        stateChanged(NEW);
    }

    /**
     * Updates the connection state of the chat client
     *
     * @param newState The new connection state
     */
    public void stateChanged(ConnectionHandler.State newState) {
        // update UI (need to be run in UI thread: see Platform.runLater())
        Platform.runLater(() -> model.setConnectButtonText((newState == CONNECTED || newState == CONFIRM_DISCONNECT) ? "Disconnect" : "Connect"));
        if (newState == CONNECTED) model.setIsConnected(true);
        if (newState == DISCONNECTED) {
            model.setIsConnected(false);
            terminateConnectionHandler();
        }
    }

    /**
     * Stores the entered username in the model
     *
     * @param userName The entered username
     */
    public void setUserName(String userName) {
        Platform.runLater(() -> model.setUserName(userName));
    }

    /**
     * Stores the entered server address in the model if another one is entered than the predefined one
     *
     * @param serverAddress The entered or predefined serverAddress
     */
    public void setServerAddress(String serverAddress) {
        Platform.runLater(() -> model.setServerAddress(serverAddress));
    }

    /**
     * Stores the entered server port in the model if another one is entered than the predefined one
     *
     * @param serverPort The entered or predefined serverPort
     */
    public void setServerPort(int serverPort) {
        Platform.runLater(() -> model.setServerPort(Integer.toString(serverPort)));
    }

    /**
     * Sends a new error to the chat window and stores it in the chatHistory of the model
     *
     * @param message The error message the is printed to the chat window
     */
    public void writeError(String message) {
        model.addNewMessage(String.format("[ERROR] %s\n", message));
    }

    /**
     * Sends a new information to the chat window and stores it in the chatHistory of the model
     *
     * @param message The information the is printed to the chat window
     */
    public void writeInfo(String message) {
        model.addNewMessage(String.format("[INFO] %s\n", message));
    }

    /**
     * Sends a new user message to one or more receivers and stores it in the chatHistory of the model
     *
     * @param sender   The username of the sender
     * @param receiver The username of the receiver(s)
     * @param payload  The message that was entered by the sender
     */
    public void writeMessage(String sender, String receiver, String payload) {
        model.addNewMessage(String.format("[%s -> %s] %s\n", sender, receiver, payload));
    }

    /**
     * Is triggered if the user closes the chat window without disconnecting before and initiates the normal disconnection procedure to release the resources
     */
    private void applicationClose() {
        connectionHandler.setState(DISCONNECTED);
        disconnect();
    }

    /**
     * Connects the user to the server after a username was entered and the user is not already connected
     */
    @FXML
    private void toggleConnection() {
        if (connectionHandler == null || !connectionHandler.isConnected()) {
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

    /**
     * Disconnects the client properly and releases the used resources (by terminating the thread)
     */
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

    /**
     * Formats the message from the user after the 'Send'-button is pressed and passes it to the {@link ClientConnectionHandler}
     */
    @FXML
    private void message() {
        String messageString = model.getMessage().strip();
        String resetMessageBox = "";

        if (connectionHandler == null) {
            writeError("No connection handler");
            return;
        } else if (messageString.equals("")) {
            writeError("Empty messages are not allowed");
            return;
        }

        model.setMessage(resetMessageBox);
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

    /**
     * Disconnects the client properly and releases the used resources (by terminating the thread)
     *
     * @throws IOException If an error occurred while trying to open the connection to the server
     */
    private void startConnectionHandler() throws IOException {
        String userName = model.getUserName();
        String serverAddress = model.getServerAddress();
        int serverPort = Integer.parseInt(model.getServerPort());
        connectionHandler = new ClientConnectionHandler(
                NetworkHandler.openConnection(serverAddress, serverPort), userName, handlerSubject, stateSubject);
        Thread connectionThread = new Thread(connectionHandler);
        connectionThread.start();
        // register window close handler
        rootPane.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowCloseHandler);
    }

    /**
     * Terminates the {@link ClientConnectionHandler} instance if the state switches to DISCONNECTED
     */
    private void terminateConnectionHandler() {
        // unregister window close handler
        rootPane.getScene().getWindow().removeEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowCloseHandler);
        if (connectionHandler != null) {
            connectionHandler.stopReceiving();
            connectionHandler = null;
        }
    }
}
