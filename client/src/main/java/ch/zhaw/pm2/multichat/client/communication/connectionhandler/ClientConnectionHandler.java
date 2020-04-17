package ch.zhaw.pm2.multichat.client.communication.connectionhandler;

import ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.communication.networkhandler.NetworkHandler;
import ch.zhaw.pm2.multichat.protocol.exceptions.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.observerpattern.HandlerSubject;
import ch.zhaw.pm2.multichat.protocol.observerpattern.StateSubject;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler.State.*;

/**
 * The ClientConnectionHandler class extends the ConnectionHandler and handles the communication with the server
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ClientConnectionHandler extends ConnectionHandler {
    public static final String USER_NONE = "";
    public static final String USER_ALL = "*";
    private static final Logger LOGGER = Logger.getLogger(ClientConnectionHandler.class.getCanonicalName());

    private HandlerSubject handlerSubject;
    private StateSubject stateSubject;

    /**
     * Creates a {@link ClientConnectionHandler} instance with the given arguments
     *
     * @param connection     The connection of the network handler
     * @param userName       The name of the user
     * @param handlerSubject the instance of the {@link HandlerSubject}
     * @param stateSubject   the instance of the {@link StateSubject}
     */
    public ClientConnectionHandler(NetworkHandler.NetworkConnection<String> CONNECTION, String userName, HandlerSubject handlerSubject, StateSubject stateSubject) {
        super(CONNECTION);
        this.handlerSubject = handlerSubject;
        this.stateSubject = stateSubject;

        this.userName = (userName == null || userName.isBlank()) ? USER_NONE : userName;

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

    /**
     * {@inheritDoc}
     */
    public void startReceiving() {
        LOGGER.info("Starting Connection Handler");
        try {
            LOGGER.info("Start receiving data...");
            while (CONNECTION.isAvailable()) {
                String data = CONNECTION.receive();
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

    /**
     * {@inheritDoc}
     */
    public void stopReceiving() {
        LOGGER.info("Closing Connection Handler to Server");
        try {
            LOGGER.info("Stop receiving data...");
            CONNECTION.close();
            LOGGER.info("Stopped receiving data.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to close connection." + e.getMessage());
        }
        LOGGER.info("Closed Connection Handler to Server");
    }

    /**
     * Establishes the connection to the server and changes the connection state accordingly
     *
     * @throws ChatProtocolException If the current state is not equals NEW
     */
    public void connect() throws ChatProtocolException {
        if (state != NEW)
            throw new ChatProtocolException("Illegal state for connect: " + state);
        this.sendData(userName, USER_NONE, DATA_TYPE_CONNECT, null);
        this.setState(CONFIRM_CONNECT);
    }

    /**
     * Terminates the connection to the server and changes the connection state accordingly
     *
     * @throws ChatProtocolException If the current state is not equals NEW
     */
    public void disconnect() throws ChatProtocolException {
        if (state != NEW && state != CONNECTED)
            throw new ChatProtocolException("Illegal state for disconnect: " + state);
        this.sendData(userName, USER_NONE, DATA_TYPE_DISCONNECT, null);
        this.setState(CONFIRM_DISCONNECT);
    }

    /**
     * Sends a message to the server
     *
     * @param receiver is the name of the receiver(s)
     * @param message  is the message string
     */
    public void message(String receiver, String message) throws ChatProtocolException {
        if (state != CONNECTED)
            throw new ChatProtocolException("Illegal state for message: " + state);
        this.sendData(userName, receiver, DATA_TYPE_MESSAGE, message);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerConnect(Map<String, String> messageStore) {
        LOGGER.log(Level.WARNING, "Illegal connect request from server");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerConfirm(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        String payload = messageStore.get("payload");
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        if (state == CONFIRM_CONNECT) {
//            this.userName = messageStore.get("receiver");
            this.userName = receiver;
            handlerSubject.update(type, payload, sender, receiver);
            LOGGER.info("CONFIRM: " + payload);
            this.setState(CONNECTED);
        } else if (state == CONFIRM_DISCONNECT) {
            handlerSubject.update(type, payload, sender, receiver);
            LOGGER.info("CONFIRM: " + payload);
            this.setState(DISCONNECTED);
        } else {
            LOGGER.log(Level.SEVERE, "Got unexpected confirm message: " + payload);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerDisconnect(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        String payload = messageStore.get("payload");
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        if (state == DISCONNECTED) {
            LOGGER.info("DISCONNECT: Already in disconnected: " + payload);
            return;
        }
        handlerSubject.update(type, payload, sender, receiver);
        LOGGER.info("DISCONNECT: " + payload);
        this.setState(DISCONNECTED);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerMessage(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        String payload = messageStore.get("payload");
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        if (state != CONNECTED) {
            LOGGER.info("MESSAGE: Illegal state " + state + " for message: " + payload);
            return;
        }
        handlerSubject.update(type, payload, sender, receiver);
        LOGGER.info("MESSAGE: From " + sender + " to " + receiver + ": " + payload);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerError(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        String payload = messageStore.get("payload");
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        handlerSubject.update(type, payload, sender, receiver);
        LOGGER.log(Level.SEVERE, "ERROR: " + payload);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerDefault(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        LOGGER.info("Unknown data type received: " + type);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerCatchChatProtocolException(ChatProtocolException e) {
        LOGGER.log(Level.SEVERE, "Error while processing data: " + e.getMessage());
        sendData(USER_NONE, userName, DATA_TYPE_ERROR, e.getMessage());
    }

    public void setState(State newState) {
        this.state = newState;
        stateSubject.update(newState);
    }

}
