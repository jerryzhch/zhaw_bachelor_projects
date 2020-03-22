package Racetrack.Exceptions;

public class CarIsCrashedExcepttion extends Exception {
	private static final long serialVersionUID = 1L;

	public CarIsCrashedExcepttion(String errorMessage) {
        super(errorMessage);
    }

    public CarIsCrashedExcepttion(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
    }
}