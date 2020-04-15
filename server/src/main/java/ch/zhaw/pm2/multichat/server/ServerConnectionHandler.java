package ch.zhaw.pm2.multichat.server;

import ch.zhaw.pm2.multichat.protocol.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.ConnectionHandler;
import ch.zhaw.pm2.multichat.protocol.NetworkHandler;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

import static ch.zhaw.pm2.multichat.protocol.ConnectionHandler.State.*;

public class ServerConnectionHandler extends ConnectionHandler {
    private volatile boolean doContinue = true;
    private static final Logger LOGGER = Logger.getLogger(ServerConnectionHandler.class.getCanonicalName());

    private static final AtomicInteger connectionCounter = new AtomicInteger(0);
    private final int connectionId = connectionCounter.incrementAndGet();
    private final HashMap<String, ServerConnectionHandler> connectionRegistry;
    private State state = NEW;

    public ServerConnectionHandler(NetworkHandler.NetworkConnection<String> connection,
                                   HashMap<String, ServerConnectionHandler> registry) {
        super(connection);
        Objects.requireNonNull(registry, "Registry must not be null");
        this.connectionRegistry = registry;
        this.userName = "Anonymous-" + connectionId;

        try {
            InputStream config = ServerConnectionHandler.class.getClassLoader().getResourceAsStream("log.properties");
            LogManager.getLogManager().readConfiguration(config);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "No log.properties", e);
        }
    }

    public String getUserName() {
        return this.userName;
    }

    public void run() {
        LOGGER.info("Starting Connection Handler for " + userName);
        try {
            LOGGER.info("Start receiving data...");
            while (connection.isAvailable() && doContinue) {
                String data = connection.receive();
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

    public void stopReceiving() {
        LOGGER.info("Closing Connection Handler for " + userName);
        try {
            LOGGER.info("Stop receiving data...");
            connection.close();
            terminateThread();
            LOGGER.info("Stopped receiving data.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to close connection." + e);
        }
        LOGGER.info("Closed Connection Handler for " + userName);
    }

    private void terminateThread() {
        doContinue = false;
        this.interrupt();
    }

    private void processData(String data) {
        try (Scanner scanner = new Scanner(data)) {
            // parse data content
            String sender;
            String receiver;
            String type;
            String payload = null;
            if (scanner.hasNextLine()) {
                sender = scanner.nextLine();
            } else {
                throw new ChatProtocolException("No Sender found");
            }
            if (scanner.hasNextLine()) {
                receiver = scanner.nextLine();
            } else {
                throw new ChatProtocolException("No Receiver found");
            }
            if (scanner.hasNextLine()) {
                type = scanner.nextLine();
            } else {
                throw new ChatProtocolException("No Type found");
            }
            if (scanner.hasNextLine()) {
                payload = scanner.nextLine();
            }

            // dispatch operation based on type parameter
            switch (type) {
                case DATA_TYPE_CONNECT:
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
                    break;
                case DATA_TYPE_CONFIRM:
                    LOGGER.info("Not expecting to receive a CONFIRM request from client");
                    break;
                case DATA_TYPE_DISCONNECT:
                    if (state == DISCONNECTED)
                        throw new ChatProtocolException("Illegal state for disconnect request: " + state);
                    if (state == CONNECTED) {
                        connectionRegistry.remove(this.userName);
                    }
                    sendData(USER_NONE, userName, DATA_TYPE_CONFIRM, "Confirm disconnect of " + userName);
                    this.state = DISCONNECTED;
                    this.stopReceiving();
                    break;
                case DATA_TYPE_MESSAGE:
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
                    break;
                case DATA_TYPE_ERROR:
                    LOGGER.log(Level.SEVERE, "Received error from client (" + sender + "): " + payload);
                    break;
                default:
                    LOGGER.log(Level.SEVERE, "Unknown data type received: " + type);

                    break;
            }
        } catch (ChatProtocolException e) {
            LOGGER.log(Level.SEVERE, "Error while processing data" + e.getMessage());
            sendData(USER_NONE, userName, DATA_TYPE_ERROR, e.getMessage());
        }
    }
}
