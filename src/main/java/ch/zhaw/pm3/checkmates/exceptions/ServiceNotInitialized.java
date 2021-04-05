package ch.zhaw.pm3.checkmates.exceptions;


/**
 * An Exception
 * @author nitscman
 */
public class ServiceNotInitialized extends Exception {

    public ServiceNotInitialized(String errorMessage) {
        super(errorMessage);
    }
}
