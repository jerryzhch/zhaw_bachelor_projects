package ch.zhaw.pm2.multichat.protocol.exceptions;

/**
 * The ChatProtocolException is thrown if an error in the chat protocol occurs
 *
 * @author: agboojer (Agboola, Jeremiah)
 */
public class ChatProtocolException extends Exception {

    /**
     * Creates a {@link ChatProtocolException} object instance with the {@code message}.
     *
     * @param message is the message of the exception.
     */
    public ChatProtocolException(String message) {
        super(message);
    }
}
