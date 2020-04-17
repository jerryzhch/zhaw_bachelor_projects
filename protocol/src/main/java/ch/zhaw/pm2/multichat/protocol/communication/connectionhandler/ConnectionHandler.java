package ch.zhaw.pm2.multichat.protocol.communication.connectionhandler;

import ch.zhaw.pm2.multichat.protocol.communication.networkhandler.NetworkHandler;
import ch.zhaw.pm2.multichat.protocol.exceptions.ChatProtocolException;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Logger;

/**
 * The ConnectionsHandler abstract class is the 'template' for the connection handler classes of client and server. It extends thread and works as one.
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public abstract class ConnectionHandler extends Thread {
    private static final Logger LOGGER = Logger.getLogger(ConnectionHandler.class.getCanonicalName());
    protected final NetworkHandler.NetworkConnection<String> CONNECTION;

    // Data types used for the Chat Protocol
    protected static final String DATA_TYPE_CONNECT = "CONNECT";
    protected static final String DATA_TYPE_CONFIRM = "CONFIRM";
    protected static final String DATA_TYPE_DISCONNECT = "DISCONNECT";
    protected static final String DATA_TYPE_MESSAGE = "MESSAGE";
    protected static final String DATA_TYPE_ERROR = "ERROR";

    protected String userName;

    protected State state;

    public enum State {
        NEW, CONNECTED, DISCONNECTED, CONFIRM_CONNECT, CONFIRM_DISCONNECT
    }

    public ConnectionHandler(NetworkHandler.NetworkConnection<String> CONNECTION) {
        Objects.requireNonNull(CONNECTION, "Connection must not be null");
        this.CONNECTION = CONNECTION;
        this.state = State.NEW;
    }

    /**
     * Thread is started here and immediately starts receiving data until the connection handler is terminated
     */
    @Override
    public void run() {
        startReceiving();
    }

    /**
     * Starts the receiving of data until connection handler is terminated
     */
    protected abstract void startReceiving();

    /**
     * Stops the receiving of data when the connection handler is terminated
     */
    protected abstract void stopReceiving();

    /**
     * Sends the data to the from a specific sender to the receiver(s)
     *
     * @param sender   The username of the sender
     * @param receiver The username of the receiver(s)
     * @param type     The type of the message
     * @param payload  The message that was entered by the sender
     */
    public void sendData(String sender, String receiver, String type, String payload) {
        if (CONNECTION.isAvailable()) {
            String data = sender + "\n" + receiver + "\n" + type + "\n" + payload + "\n";
            try {
                CONNECTION.send(data);
            } catch (SocketException e) {
                LOGGER.info(this.getClass() + "Connection closed: " + e.getMessage());
            } catch (EOFException e) {
                LOGGER.info(this.getClass() + "Connection terminated by remote");
            } catch (IOException e) {
                LOGGER.info(this.getClass() + "Communication error: " + e.getMessage());
            }
        }
    }

    /**
     * Is executed if the type of the message sent data is DATA_TYPE_CONNECT
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     * @throws ChatProtocolException If the received data is invalid
     */
    protected abstract void caseHandlerConnect(Map<String, String> messageStore) throws ChatProtocolException;

    /**
     * Is executed if the type of the message sent data is DATA_TYPE_CONFIRM
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     */
    protected abstract void caseHandlerConfirm(Map<String, String> messageStore);

    /**
     * Is executed if the type of the message sent data is DATA_TYPE_DISCONNECT
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     * @throws ChatProtocolException If the received data is invalid
     */
    protected abstract void caseHandlerDisconnect(Map<String, String> messageStore) throws ChatProtocolException;

    /**
     * Is executed if the type of the message sent data is DATA_TYPE_MESSAGE
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     * @throws ChatProtocolException If the received data is invalid
     */
    protected abstract void caseHandlerMessage(Map<String, String> messageStore) throws ChatProtocolException;

    /**
     * Is executed if the type of the message sent data is DATA_TYPE_ERROR
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     */
    protected abstract void caseHandlerError(Map<String, String> messageStore);

    /**
     * Is executed if the type of the message sent data does not math any data type
     *
     * @param messageStore stores the necessary information about a message in a HashMap
     */
    protected abstract void caseHandlerDefault(Map<String, String> messageStore);

    /**
     * Handles error which can appear in processData
     *
     * @param e error message of {@link ChatProtocolException}
     */
    protected abstract void caseHandlerCatchChatProtocolException(ChatProtocolException e);

    /**
     * Processes the data and stores it (reformatted) in a {@link HashMap}
     *
     * @param data is the data that has to be processed
     */
    protected void processData(String data) {
        Map<String, String> messageStore = new HashMap<>();
        try (Scanner scanner = new Scanner(data)) {
            // parse data content
            String sender;
            String receiver;
            String type;
            String payload;
            if (scanner.hasNextLine()) {
                sender = scanner.nextLine();
                messageStore.put("sender", sender);
            } else {
                throw new ChatProtocolException("No Sender found");
            }
            if (scanner.hasNextLine()) {
                receiver = scanner.nextLine();
                messageStore.put("receiver", receiver);
            } else {
                throw new ChatProtocolException("No Receiver found");
            }
            if (scanner.hasNextLine()) {
                type = scanner.nextLine();
                messageStore.put("type", type);
            } else {
                throw new ChatProtocolException("No Type found");
            }
            if (scanner.hasNextLine()) {
                payload = scanner.nextLine();
                messageStore.put("payload", payload);
            }
            // dispatch operation based on type parameter
            switch (type) {
                case DATA_TYPE_CONNECT:
                    caseHandlerConnect(messageStore);
                    break;
                case DATA_TYPE_CONFIRM:
                    caseHandlerConfirm(messageStore);
                    break;
                case DATA_TYPE_DISCONNECT:
                    caseHandlerDisconnect(messageStore);
                    break;
                case DATA_TYPE_MESSAGE:
                    caseHandlerMessage(messageStore);
                    break;
                case DATA_TYPE_ERROR:
                    caseHandlerError(messageStore);
                    break;
                default:
                    caseHandlerDefault(messageStore);
                    break;
            }
        } catch (ChatProtocolException e) {
            caseHandlerCatchChatProtocolException(e);
        }
    }
}