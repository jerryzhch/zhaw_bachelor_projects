package ch.zhaw.pm3.checkmates.exceptions;

/**
 * UnequalBoardsException
 *
 * @author nitscman
 */
public class UnequalBoardsException extends Exception {

    public UnequalBoardsException() {
        super("Length of array needs to be the same\n");
    }
}
