package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.protocol.NetworkHandler;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * author: agboojer (Agboola, Jeremiah)
 *
 * ChatModel implements the Model property of the Chat logic within the MVC-Pattern. It receives the data updates from
 * the ChatWindowController (Controller), stores them into the fields and notifies the Controller directly (through the
 * bind methods in the Controller)
 */
public class ChatModel {
    private final StringProperty chatHistory = new SimpleStringProperty("");
    private final StringProperty connectButtonText = new SimpleStringProperty("Connect");
    private final StringProperty message = new SimpleStringProperty("");
    private final StringProperty serverPort = new SimpleStringProperty(String.valueOf(NetworkHandler.DEFAULT_PORT));
    private final StringProperty serverAddress = new SimpleStringProperty(NetworkHandler.DEFAULT_ADDRESS.getCanonicalHostName());
    private final StringProperty userName = new SimpleStringProperty("");
    private final BooleanProperty isConnected = new SimpleBooleanProperty(false);

    /*
        Add message to chat history and print
    */
    public void addNewMessage(String newMessage) {
        String oldChatHistory = getChatHistory();
        setChatHistory(oldChatHistory + newMessage);
    }

    // Property Methods
    //--------------------
    public StringProperty chatHistoryProperty() {
        return chatHistory;
    }

    public StringProperty connectButtonTextProperty() {
        return connectButtonText;
    }

    public StringProperty messageProperty() {
        return message;
    }

    public StringProperty serverPortProperty() {
        return serverPort;
    }

    public StringProperty serverAddressProperty() {
        return serverAddress;
    }

    public StringProperty userNameProperty() {
        return userName;
    }
    //--------------------

    // Get Methods
    //--------------------
    public String getMessage() {
        return message.get();
    }

    public String getServerPort() {
        return serverPort.get();
    }

    public String getServerAddress() {
        return serverAddress.get();
    }

    public String getUserName() {
        return userName.get();
    }

    public BooleanProperty isConnectedProperty() {
        return isConnected;
    }

    private String getChatHistory() {
        return chatHistory.get();
    }
    //--------------------


	// Set methods
    //--------------------
    public void setServerPort(String value) {
        serverPort.set(value);
    }

    public void setServerAddress(String value) {
        serverAddress.set(value);
    }

    public void setUserName(String name) {
        userName.set(name);
    }

    public void setConnectButtonText(String text) {
        connectButtonText.set(text);
    }

    public void setMessage(String msg) {
        message.set(msg);
    }

    public void setIsConnected(boolean connected) {
        isConnected.set(connected);
    }

    public void setChatHistory(String chatMsg) {
        chatHistory.set(chatMsg);
    }
    //--------------------
}