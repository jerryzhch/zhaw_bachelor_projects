package ch.zhaw.pm2.multichat.protocol.observerpattern;

import ch.zhaw.pm2.multichat.protocol.communication.connectionhandler.ConnectionHandler;

/**
 * The Observer interface defines the general fields of a observer class
 *
 * @author: egolfmar (Egolf, Marc)
 */
public interface Observer {

    /**
     * Writes the message in the chat window dependend on the type
     *
     * @param type     The type of the message
     * @param message  The body/payload of the message
     * @param sender   The username of the sender
     * @param receiver The username of the receiver(s)
     */
    void updateHandler(String type, String message, String sender, String receiver);

    /**
     * Changes the current state of the chat client
     *
     * @param newState is the new state of the chat client
     */
    void updateState(ConnectionHandler.State newState);
}
