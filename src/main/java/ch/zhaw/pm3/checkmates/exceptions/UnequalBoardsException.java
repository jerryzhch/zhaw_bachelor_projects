package ch.zhaw.pm3.checkmates.exceptions;

/**
 * An Exception
 * @author nitscman
 */
public class UnequalBoardsException extends Exception {
    public UnequalBoardsException() {
        super("Length of array needs to be the same\n");
    }
}
