package Racetrack.strategy;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import Racetrack.PositionVector.Direction;

/**
 * The Strategy MoveList class is a move strategy that is based on a list with
 * pre-defined moves
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class StrategyMoveList implements MoveStrategy {

    private ArrayList<Direction> listOfDirections;

    /**
     * Get the move directions from a provided move list
     *
     * @param moveListFile is a {@link File} object instance
     */
    public StrategyMoveList(File moveListFile) {
	listOfDirections = new ArrayList<Direction>();

	try (Scanner sc = new Scanner(moveListFile)) {
	    while (sc.hasNext()) {
		String direction = sc.nextLine();

		this.listOfDirections.add(Direction.valueOf(direction));
	    }
	} catch (FileNotFoundException e) {
	    System.out.println("File not Found");
	}
    }

    @Override
    public Direction nextMove() {
	return listOfDirections.size() > 0 ? listOfDirections.remove(0) : Direction.NONE;
    }
}
