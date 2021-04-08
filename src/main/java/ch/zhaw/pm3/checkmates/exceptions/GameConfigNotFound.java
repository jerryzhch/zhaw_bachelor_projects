package ch.zhaw.pm3.checkmates.exceptions;


/**
 * An Exception
 * @author nitscman
 */
public class GameConfigNotFound extends Exception {

    public GameConfigNotFound(String errorMessage) {
        super(errorMessage);
    }
}
