package ch.zhaw.pm2.multichat.client;

import ch.zhaw.pm2.multichat.protocol.ChatProtocolException;
import ch.zhaw.pm2.multichat.protocol.NetworkHandler;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.util.Scanner;

import static ch.zhaw.pm2.multichat.client.ClientConnectionHandler.State.*;

public class ClientConnectionHandler {
    public static final String USER_NONE = "";
    public static final String USER_ALL = "*";

    // Data types used for the Chat Protocol
    private static final String DATA_TYPE_CONNECT = "CONNECT";
    private static final String DATA_TYPE_CONFIRM = "CONFIRM";
    private static final String DATA_TYPE_DISCONNECT = "DISCONNECT";
    private static final String DATA_TYPE_MESSAGE = "MESSAGE";
    private static final String DATA_TYPE_ERROR = "ERROR";

    private String userName;
    private State state = NEW;

    private final NetworkHandler.NetworkConnection<String> connection;
    private final ChatWindowController controller;

    enum State {
        NEW, CONFIRM_CONNECT, CONNECTED, CONFIRM_DISCONNECT, DISCONNECTED
    }

    public ClientConnectionHandler(NetworkHandler.NetworkConnection<String> connection,
                                   String userName,
                                   ChatWindowController controller) {
        this.connection = connection;
        this.userName = (userName == null || userName.isBlank()) ? USER_NONE : userName;
        this.controller = controller;
    }

    public State getState() {
        return this.state;
    }

    public void setState(State newState) {
        this.state = newState;
        controller.stateChanged(newState);
    }

    public void startReceiving() {
        Thread tClient = new Thread(() -> {
            System.out.println("Starting Connection Handler");
            try {
                System.out.println("Start receiving data...");
                while (connection.isAvailable()) {
                    String data = connection.receive();
                    processData(data);
                }
                System.out.println("Stopped receiving data");
            } catch (SocketException e) {
                System.out.println("Connection terminated locally");
                this.setState(DISCONNECTED);
                controller.disableSendButton(true);
                System.err.println("Unregistered because connection terminated" + e.getMessage());
            } catch (EOFException e) {
                System.out.println("Connection terminated by remote");
                this.setState(DISCONNECTED);
                controller.disableSendButton(true);
                System.err.println("Unregistered because connection terminated" + e.getMessage());
            } catch (IOException e) {
                System.err.println("Communication error" + e);
            } catch (ClassNotFoundException e) {
                System.err.println("Received object of unknown type" + e.getMessage());
            }
            System.out.println("Stopped Connection Handler");
        });
        tClient.start();
    }

    public void stopReceiving() {
        System.out.println("Closing Connection Handler to Server");
        try {
            System.out.println("Stop receiving data...");
            connection.close();
            System.out.println("Stopped receiving data.");
        } catch (IOException e) {
            System.err.println("Failed to close connection." + e.getMessage());
        }
        System.out.println("Closed Connection Handler to Server");
    }

    public void sendData(String sender, String receiver, String type, String payload) {
        if (connection.isAvailable()) {
            new StringBuilder();
            String data = sender + "\n" + receiver + "\n" + type + "\n" + payload + "\n";
            try {
                connection.send(data);
            } catch (SocketException e) {
                System.err.println("Connection closed: " + e.getMessage());
            } catch (EOFException e) {
                System.out.println("Connection terminated by remote");
            } catch (IOException e) {
                System.err.println("Communication error: " + e.getMessage());
            }
        }
    }

    public void connect() throws ChatProtocolException {
        if (state != NEW) throw new ChatProtocolException("Illegal state for connect: " + state);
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
        if (state != CONNECTED) throw new ChatProtocolException("Illegal state for message: " + state);
        this.sendData(userName, receiver, DATA_TYPE_MESSAGE, message);
    }

    private void processData(String data) {
        try {
            // parse data content
            Scanner scanner = new Scanner(data);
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
                    System.err.println("Illegal connect request from server");
                    break;
                case DATA_TYPE_CONFIRM:
                    if (state == CONFIRM_CONNECT) {
                        this.userName = receiver;
                        controller.setUserName(userName);
                        controller.setServerPort(connection.getRemotePort());
                        controller.setServerAddress(connection.getRemoteHost());
                        controller.writeInfo(payload);
                        System.out.println("CONFIRM: " + payload);
                        this.setState(CONNECTED);
                        controller.disableSendButton(false);
                    } else if (state == CONFIRM_DISCONNECT) {
                        controller.writeInfo(payload);
                        System.out.println("CONFIRM: " + payload);
                        this.setState(DISCONNECTED);
                        controller.disableSendButton(true);
                    } else {
                        System.err.println("Got unexpected confirm message: " + payload);
                    }
                    break;
                case DATA_TYPE_DISCONNECT:
                    if (state == DISCONNECTED) {
                        System.out.println("DISCONNECT: Already in disconnected: " + payload);
                        return;
                    }
                    controller.writeInfo(payload);
                    System.out.println("DISCONNECT: " + payload);
                    this.setState(DISCONNECTED);
                    controller.disableSendButton(true);
                    break;
                case DATA_TYPE_MESSAGE:
                    if (state != CONNECTED) {
                        System.out.println("MESSAGE: Illegal state " + state + " for message: " + payload);
                        return;
                    }
                    controller.writeMessage(sender, receiver, payload);
                    System.out.println("MESSAGE: From " + sender + " to " + receiver + ": " + payload);
                    break;
                case DATA_TYPE_ERROR:
                    controller.writeError(payload);
                    System.out.println("ERROR: " + payload);
                    break;
                default:
                    System.out.println("Unknown data type received: " + type);
                    break;
            }
        } catch (ChatProtocolException e) {
            System.err.println("Error while processing data: " + e.getMessage());
            sendData(USER_NONE, userName, DATA_TYPE_ERROR, e.getMessage());
        }
    }

}
