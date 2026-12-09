package Racetrack.exceptions;

public class InvalidTrackFormatException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidTrackFormatException(String errorMessage) {
        super(errorMessage);
    }

    public InvalidTrackFormatException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
