package Racetrack.strategy;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import Racetrack.PositionVector.Direction;

public class StrategyMoveList implements MoveStrategy {

	private ArrayList<Direction> listOfDirections;

	public StrategyMoveList(File moveListFile) {
		listOfDirections = new ArrayList<Direction>();

		try (Scanner sc = new Scanner(moveListFile)) {
			while (sc.hasNext()) {
				String direction = sc.nextLine();

				this.listOfDirections.add(Direction.valueOf(direction));
				System.out.println(direction);
			}
		} catch (FileNotFoundException e) {
			System.out.println("File not Found");
		}
	}

	@Override
	public Direction nextMove() {
		Direction dir = listOfDirections.remove(0);
		return dir;
	}
}
