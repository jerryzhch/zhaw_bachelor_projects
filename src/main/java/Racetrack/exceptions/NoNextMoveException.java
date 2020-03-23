package Racetrack.exceptions;

public class NoNextMoveException extends Exception {
    private static final long serialVersionUID = 1L;

    public NoNextMoveException(String errorMessage) {
        super(errorMessage);
    }

    public NoNextMoveException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
