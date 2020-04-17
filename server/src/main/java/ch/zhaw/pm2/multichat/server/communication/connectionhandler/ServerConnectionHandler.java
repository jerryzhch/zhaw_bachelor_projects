package ch.zhaw.pm2.multichat.server.communication.connectionhandler;

import ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.communication.networkhandler.NetworkHandler;
import ch.zhaw.pm2.multichat.protocol.exceptions.ChatProtocolException;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler.State.*;

/**
 * The ServerConnectionHandler class extends the ConnectionHandler and handles the communication with the client
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ServerConnectionHandler extends ConnectionHandler {
    private static final Logger LOGGER = Logger.getLogger(ServerConnectionHandler.class.getCanonicalName());
    private static final String USER_NONE = "";
    private static final String USER_ALL = "*";
    private volatile boolean doContinue = true;

    private static final AtomicInteger CONNECTION_COUNTER = new AtomicInteger(0);
    private final Map<String, ServerConnectionHandler> connectionRegistry;

    /**
     * Creates a {@link ServerConnectionHandler} instance with the given arguments
     *
     * @param CONNECTION The connection of the network handler
     */
    public ServerConnectionHandler(NetworkHandler.NetworkConnection<String> CONNECTION,
                                   HashMap<String, ServerConnectionHandler> registry) {
        super(CONNECTION);
        Objects.requireNonNull(registry, "Registry must not be null");
        this.connectionRegistry = registry;
        this.userName = "Anonymous-" + CONNECTION_COUNTER.incrementAndGet();

        try {
            InputStream config = ServerConnectionHandler.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    public void startReceiving() {
        LOGGER.info("Starting Connection Handler for " + userName);
        try {
            LOGGER.info("Start receiving data...");
            while (CONNECTION.isAvailable() && doContinue) {
                String data = CONNECTION.receive();
                processData(data);
            }
            LOGGER.info("Stopped receiving data");
        } catch (SocketException e) {
            LOGGER.info("Connection terminated locally");
            connectionRegistry.remove(userName);
            LOGGER.log(Level.SEVERE, "Unregistered because client connection terminated: " + userName + " " + e.getMessage());
        } catch (EOFException e) {
            LOGGER.info("Connection terminated by remote");
            connectionRegistry.remove(userName);
            LOGGER.log(Level.SEVERE, "Unregistered because client connection terminated: " + userName + " " + e.getMessage());
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Communication error: ", e);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Received object of unknown type: " + e.getMessage());
        }
        LOGGER.info("Stopping Connection Handler for " + userName);
    }

    public String getUserName() {
        return this.userName;
    }

    /**
     * {@inheritDoc}
     */
    protected void stopReceiving() {
        LOGGER.info("Closing Connection Handler for " + userName);
        try {
            LOGGER.info("Stop receiving data...");
            CONNECTION.close();
            terminateThread();
            LOGGER.info("Stopped receiving data.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to close connection." + e);
        }
        LOGGER.info("Closed Connection Handler for " + userName);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerConnect(Map<String, String> messageStore) throws ChatProtocolException {
        String sender = messageStore.get("sender");
        if (this.state != NEW)
            throw new ChatProtocolException("Illegal state for connect request: " + state);
        if (sender == null || sender.isBlank())
            sender = this.userName;
        if (connectionRegistry.containsKey(sender))
            throw new ChatProtocolException("User name already taken: " + sender);
        this.userName = sender;
        connectionRegistry.put(userName, this);
        sendData(USER_NONE, userName, DATA_TYPE_CONFIRM, "Registration successful for " + userName);
        this.state = CONNECTED;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerConfirm(Map<String, String> messageStore) {
        LOGGER.info("Not expecting to receive a CONFIRM request from client");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerDisconnect(Map<String, String> messageStore) throws ChatProtocolException {
        if (state == DISCONNECTED)
            throw new ChatProtocolException("Illegal state for disconnect request: " + state);
        if (state == CONNECTED) {
            connectionRegistry.remove(this.userName);
        }
        sendData(USER_NONE, userName, DATA_TYPE_CONFIRM, "Confirm disconnect of " + userName);
        this.state = DISCONNECTED;
        this.stopReceiving();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerMessage(Map<String, String> messageStore) throws ChatProtocolException {
        String sender = messageStore.get("sender");
        String receiver = messageStore.get("receiver");
        String type = messageStore.get("type");
        String payload = messageStore.get("payload");
        if (state != CONNECTED)
            throw new ChatProtocolException("Illegal state for message request: " + state);
        if (USER_ALL.equals(receiver)) {
            for (ServerConnectionHandler handler : connectionRegistry.values()) {
                handler.sendData(sender, receiver, type, payload);
            }
        } else {
            ServerConnectionHandler handler = connectionRegistry.get(receiver);
            if (handler != null) {
                handler.sendData(sender, receiver, type, payload);
            } else {
                this.sendData(USER_NONE, userName, DATA_TYPE_ERROR, "Unknown User: " + receiver);
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerError(Map<String, String> messageStore) {
        String sender = messageStore.get("sender");
        String payload = messageStore.get("payload");
        LOGGER.log(Level.SEVERE, "Received error from client (" + sender + "): " + payload);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerDefault(Map<String, String> messageStore) {
        String type = messageStore.get("type");
        LOGGER.log(Level.SEVERE, "Unknown data type received: " + type);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void caseHandlerCatchChatProtocolException(ChatProtocolException e) {
        LOGGER.log(Level.SEVERE, "Error while processing data" + e.getMessage());
        sendData(USER_NONE, userName, DATA_TYPE_ERROR, e.getMessage());

    }

    /**
     * Terminates the current thread to release the resources
     */
    private void terminateThread() {
        doContinue = false;
        this.interrupt();
    }
}
