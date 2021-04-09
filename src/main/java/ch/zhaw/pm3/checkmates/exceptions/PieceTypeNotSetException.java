package ch.zhaw.pm3.checkmates.exceptions;


/**
 * PieceTypeNotSetException
 *
 * @author nitscman
 */
public class PieceTypeNotSetException extends Exception {
    public PieceTypeNotSetException() {
        super("PieceType needs to be set first");
    }
}
