package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.protocol.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.NetworkHandler;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static ch.zhaw.pm2.multichat.protocol.ConnectionHandler.State.*;

public class ClientConnectionHandler extends ConnectionHandler {
    public static final String USER_NONE = "";
    public static final String USER_ALL = "*";
    private static final Logger LOGGER = Logger.getLogger(ClientConnectionHandler.class.getCanonicalName());
    private final ChatWindowController controller;

    private State state = NEW;

    public ClientConnectionHandler(NetworkHandler.NetworkConnection<String> connection, String userName,
                                   ChatWindowController controller) {
        super(connection);
        this.userName = (userName == null || userName.isBlank()) ? USER_NONE : userName;
        this.controller = controller;

        try {
            InputStream config = ClientConnectionHandler.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
    }

    public boolean isConnected() {
        return this.state == CONNECTED;
    }

    protected void setState(State newState) {
        this.state = newState;
        controller.stateChanged(newState);
    }

    public void run() {
        LOGGER.info("Starting Connection Handler");
        try {
            LOGGER.info("Start receiving data...");
            while (connection.isAvailable()) {
                String data = connection.receive();
                processData(data);
            }
            LOGGER.info("Stopped receiving data");
        } catch (SocketException e) {
            LOGGER.info("Connection terminated locally");
            this.setState(DISCONNECTED);
            LOGGER.log(Level.SEVERE, "Unregistered because connection terminated" + e.getMessage());
        } catch (EOFException e) {
            LOGGER.info("Connection terminated by remote");
            this.setState(DISCONNECTED);
            LOGGER.log(Level.SEVERE, "Unregistered because connection terminated" + e.getMessage());
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Communication error" + e);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Received object of unknown type" + e.getMessage());
        }
        LOGGER.info("Stopped Connection Handler");
    }

    protected void stopReceiving() {
        LOGGER.info("Closing Connection Handler to Server");
        try {
            LOGGER.info("Stop receiving data...");
            connection.close();
            // super.terminate();
            LOGGER.info("Stopped receiving data.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to close connection." + e.getMessage());
        }
        LOGGER.info("Closed Connection Handler to Server");
    }

    public void connect() throws ChatProtocolException {
        if (state != NEW)
            throw new ChatProtocolException("Illegal state for connect: " + state);
        this.sendData(userName, USER_NONE, DATA_TYPE_CONNECT, null);
        this.setState(CONFIRM_CONNECT);
    }

    public void disconnect() throws ChatProtocolException {
        if (state != NEW && state != CONNECTED)
            throw new ChatProtocolException("Illegal state for disconnect: " + state);
        this.sendData(userName, USER_NONE, DATA_TYPE_DISCONNECT, null);
        this.setState(CONFIRM_DISCONNECT);
    }

    public void message(String receiver, String message) throws ChatProtocolException {
        if (state != CONNECTED)
            throw new ChatProtocolException("Illegal state for message: " + state);
        this.sendData(userName, receiver, DATA_TYPE_MESSAGE, message);
    }

    // Methods to handle the cases in the switch/case-block of processData();
    @Override
    protected void caseHandlerConnect(HashMap<String, String> messageStore) {
        LOGGER.log(Level.WARNING, "Illegal connect request from server");
    }

    @Override
    protected void caseHandlerConfirm(HashMap<String, String> messageStore) {
        String payload = messageStore.get("payload");
        if (state == CONFIRM_CONNECT) {
            this.userName = messageStore.get("receiver");
            controller.setUserName(userName);
            controller.setServerPort(connection.getRemotePort());
            controller.setServerAddress(connection.getRemoteHost());
            controller.writeInfo(payload);
            LOGGER.info("CONFIRM: " + payload);
            this.setState(CONNECTED);
        } else if (state == CONFIRM_DISCONNECT) {
            controller.writeInfo(payload);
            LOGGER.info("CONFIRM: " + payload);
            this.setState(DISCONNECTED);
        } else {
            LOGGER.log(Level.SEVERE, "Got unexpected confirm message: " + payload);
        }
    }

    @Override
    protected void caseHandlerDisconnect(HashMap<String, String> messageStore) {
        String payload = messageStore.get("payload");
        if (state == DISCONNECTED) {
            LOGGER.info("DISCONNECT: Already in disconnected: " + payload);
            return;
        }
        controller.writeInfo(payload);
        LOGGER.info("DISCONNECT: " + payload);
        this.setState(DISCONNECTED);
    }

    @Override
    protected void caseHandlerMessage(HashMap<String, String> messageStore) {
        String payload = messageStore.get("payload");
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        if (state != CONNECTED) {
            LOGGER.info("MESSAGE: Illegal state " + state + " for message: " + payload);
            return;
        }
        controller.writeMessage(sender, receiver, payload);
        LOGGER.info("MESSAGE: From " + sender + " to " + receiver + ": " + payload);
    }

    @Override
    protected void caseHandlerError(HashMap<String, String> messageStore) {
        String payload = messageStore.get("payload");
        controller.writeError(payload);
        LOGGER.log(Level.SEVERE, "ERROR: " + payload);
    }

    @Override
    protected void caseHandlerDefault(HashMap<String, String> messageStore) {
        String type = messageStore.get("type");
        LOGGER.info("Unknown data type received: " + type);
    }

    @Override
    protected void caseHandlerCatchChatProtocolException(ChatProtocolException e) {
        LOGGER.log(Level.SEVERE, "Error while processing data: " + e.getMessage());
        sendData(USER_NONE, userName, DATA_TYPE_ERROR, e.getMessage());
    }

}
