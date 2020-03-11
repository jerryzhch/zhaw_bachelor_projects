package Racetrack.strategy;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import Racetrack.PositionVector.Direction;

public class StrategyMoveList implements MoveStrategy {

	private ArrayList<Direction> listOfDirections;

	public StrategyMoveList(String filenamefileName) {
		listOfDirections = new ArrayList<Direction>();

		// parse file

	}

	private void parseFile(File moveListFile) throws IOException {
		if (moveListFile.canRead()) {
			BufferedReader br = new BufferedReader(new FileReader(moveListFile));

			String st;
			while ((st = br.readLine()) != null) {
				listOfDirections.add(Direction.valueOf(st));
			}
		}
	}

	@Override
	public Direction nextMove() {
		return listOfDirections.size() > 0 ? listOfDirections.remove(0) : null;
	}

}
