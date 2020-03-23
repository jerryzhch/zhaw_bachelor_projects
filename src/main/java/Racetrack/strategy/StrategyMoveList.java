package Racetrack.strategy;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

import Racetrack.PositionVector.Direction;

/**
 * The Strategy MoveList class is a move strategy that is based on a list with pre-defined moves
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class StrategyMoveList implements MoveStrategy {

    private List<Direction> listOfDirections;
    private static final Logger LOGGER = Logger.getLogger(StrategyMoveList.class.getName());

	private ArrayList<Direction> listOfDirections;

    /**
     * Get the move directions from a provided move list
     *
     * @param moveListFile is a {@link File} object instance
     */
	public StrategyMoveList(File moveListFile) {
		listOfDirections = new ArrayList<Direction>();

		try (Scanner sc = new Scanner(moveListFile)) {

	LOGGER.log(Level.INFO, String.format("Trying to read file %s", moveListFile.getName()));
	try (Scanner sc = new Scanner(moveListFile)) {
	    while (sc.hasNext()) {
		this.listOfDirections.add(Direction.valueOf(sc.nextLine()));
	    }
	} catch (Exception e) {
	    LOGGER.log(Level.SEVERE, "File could not be read.", e);
	}
    }

    @Override
    public Direction nextMove() {
	return listOfDirections.size() > 0 ? listOfDirections.remove(0) : Direction.NONE;
    }
}
