package ch.zhaw.pm2.multichat.protocol;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.util.Objects;

public abstract class ConnectionHandler implements Runnable {
    protected final NetworkHandler.NetworkConnection<String> connection;
    // Data types used for the Chat Protocol
    protected static final String DATA_TYPE_CONNECT = "CONNECT";
    protected static final String DATA_TYPE_CONFIRM = "CONFIRM";
    protected static final String DATA_TYPE_DISCONNECT = "DISCONNECT";
    protected static final String DATA_TYPE_MESSAGE = "MESSAGE";
    protected static final String DATA_TYPE_ERROR = "ERROR";

    public static final String USER_NONE = "";
    public static final String USER_ALL = "*";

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
    public void run() {
        startReceiving();
    }

    public String getUserName() {
        return this.userName;
    }

    public abstract void startReceiving();

    public abstract void stopReceiving();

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
}