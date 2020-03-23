package Racetrack.exceptions;

public class CarIsCrashedException extends Exception {
	private static final long serialVersionUID = 1L;

	public CarIsCrashedException(String errorMessage) {
        super(errorMessage);
    }

    public CarIsCrashedException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}
