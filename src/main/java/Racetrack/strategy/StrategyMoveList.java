package Racetrack.strategy;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

import Racetrack.PositionVector.Direction;

public class StrategyMoveList implements MoveStrategy {

    private List<Direction> listOfDirections;
    private static final Logger LOGGER = Logger.getLogger(StrategyMoveList.class.getName());

    public StrategyMoveList(File moveListFile) {
	listOfDirections = new ArrayList<Direction>();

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
