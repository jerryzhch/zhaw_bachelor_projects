package ch.zhaw.pm2.multichat.protocol;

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

    /**
     * Creates a {@link ChatProtocolException} object instance with the given arguments.
     *
     * @param message is the message of the exception.
     * @param cause is the reason of the exception
     */
    public ChatProtocolException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Creates a {@link ChatProtocolException} object instance with the given {@code cause}.
     *
     * @param cause is the reason of the exception
     */
    public ChatProtocolException(Throwable cause) {
        super(cause);
    }

}
