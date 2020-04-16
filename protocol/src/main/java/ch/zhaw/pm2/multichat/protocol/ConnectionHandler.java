package ch.zhaw.pm2.multichat.protocol;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

/**
 * author: agboojer (Agboola, Jeremiah)
 * This class implements the common methods used to communicate on the Multichat program. The abstract methods
 * are ought to be implemented in the subclasses depending on their task.
 */
public abstract class ConnectionHandler extends Thread {
    protected final NetworkHandler.NetworkConnection<String> connection;
    // Data types used for the Chat Protocol
    protected static final String DATA_TYPE_CONNECT = "CONNECT";
    protected static final String DATA_TYPE_CONFIRM = "CONFIRM";
    protected static final String DATA_TYPE_DISCONNECT = "DISCONNECT";
    protected static final String DATA_TYPE_MESSAGE = "MESSAGE";
    protected static final String DATA_TYPE_ERROR = "ERROR";

    protected String userName;

    protected State state;

    public enum State {
        NEW, CONNECTED, DISCONNECTED, CONFIRM_CONNECT, CONFIRM_DISCONNECT;
    }

    public ConnectionHandler(NetworkHandler.NetworkConnection<String> connection) {
        Objects.requireNonNull(connection, "Connection must not be null");
        this.connection = connection;
        this.state = State.NEW;
    }

    @Override
    public abstract void run();

    public void sendData(String sender, String receiver, String type, String payload) {
        if (connection.isAvailable()) {
            String data = sender + "\n" + receiver + "\n" + type + "\n" + payload + "\n";
            try {
                connection.send(data);
            } catch (SocketException e) {
                System.out.println("Connection closed: " + e.getMessage());
            } catch (EOFException e) {
                System.out.println("Connection terminated by remote");
            } catch (IOException e) {
                System.out.println("Communication error: " + e.getMessage());
            }
        }
    }

    protected abstract void stopReceiving();

    protected abstract void caseHandlerConnect(HashMap<String, String> messageStore) throws ChatProtocolException;

    protected abstract void caseHandlerConfirm(HashMap<String, String> messageStore);

    protected abstract void caseHandlerDisconnect(HashMap<String, String> messageStore) throws ChatProtocolException;

    protected abstract void caseHandlerMessage(HashMap<String, String> messageStore) throws ChatProtocolException;

    protected abstract void caseHandlerError(HashMap<String, String> messageStore);

    protected abstract void caseHandlerDefault(HashMap<String, String> messageStore);

    protected abstract void caseHandlerCatchChatProtocolException(ChatProtocolException e);

    protected void processData(String data) {
        HashMap<String, String> messageStore = new HashMap<>();
        try (Scanner scanner = new Scanner(data)) {
            // parse data content
            String sender;
            String receiver;
            String type;
            String payload = null;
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