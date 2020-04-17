package ch.zhaw.pm2.multichat.client.controller;

import ch.zhaw.pm2.multichat.client.communication.connectionhandler.ClientConnectionHandler;
import ch.zhaw.pm2.multichat.client.model.ChatModel;
import ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.communication.networkhandler.NetworkHandler;
import ch.zhaw.pm2.multichat.protocol.exceptions.ChatProtocolException;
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

import static ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler.State.*;

/**
 * ChatWindowController implements the Controller property of the Chat logic within the MVC-Pattern and sends data
 * updates to the ChatModel (Model) after receiving actions from the ClientUI (View)
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ChatWindowController implements Observer {
    private static final Logger LOGGER = Logger.getLogger(ChatWindowController.class.getCanonicalName());
    private final Pattern MESSAGE_PATTERN = Pattern.compile("^(?:@(\\w*))?\\s*(.*)$");
    private ClientConnectionHandler clientConnectionHandler;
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
     * {@inheritDoc}
     */
    @Override
    public void updateHandler(String type, String message, String sender, String receiver) {
        switch (type) {
            case "CONFIRM":
            case "DISCONNECTED":
                writeInfo(message);
                break;
            case "MESSAGE":
                writeMessage(sender, receiver, message);
                break;
            case "ERROR":
                writeError(message);
                break;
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
        clientConnectionHandler.setState(DISCONNECTED);
        disconnect();
    }

    /**
     * Connects the user to the server after a username was entered and the user is not already connected
     */
    @FXML
    private void toggleConnection() {
        if (clientConnectionHandler == null || !clientConnectionHandler.isConnected()) {
            try {
                startConnectionHandler();
                clientConnectionHandler.connect();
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
        if (clientConnectionHandler == null) {
            writeError("No connection handler");
            return;
        }
        try {
            clientConnectionHandler.disconnect();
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

        if (clientConnectionHandler == null) {
            writeError("No connection handler");
            return;
        } else if (messageString.equals("")) {
            writeError("Empty messages are not allowed");
            return;
        }

        model.setMessage(resetMessageBox);
        Matcher matcher = MESSAGE_PATTERN.matcher(messageString);
        if (matcher.find()) {
            String receiver = matcher.group(1);
            String message = matcher.group(2);
            if (receiver == null || receiver.isBlank()) receiver = ClientConnectionHandler.USER_ALL;
            try {
                clientConnectionHandler.message(receiver, message);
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
        clientConnectionHandler = new ClientConnectionHandler(
                NetworkHandler.openConnection(serverAddress, serverPort), userName, handlerSubject, stateSubject);
        Thread connectionThread = new Thread(clientConnectionHandler);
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
        if (clientConnectionHandler != null) {
            clientConnectionHandler.stopReceiving();
            clientConnectionHandler = null;
        }
    }
}
