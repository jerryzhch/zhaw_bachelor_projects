package Racetrack.strategy;

import java.io.File; // Import the File class
import java.util.ArrayList;
import java.util.Scanner; // Import the Scanner class to read text files

import Racetrack.Car;
import Racetrack.PositionVector;
import Racetrack.exceptions.NoNextMoveException;
import Racetrack.PositionVector.Direction;

/**
 * The StrategyPathFollow class is a special move strategy that is based on an algorithm
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class PathFollowingStrategy implements MoveStrategy {

	private ArrayList<PositionVector> positionsList;
	private Car car;
	private PositionVector initPosition;
	private PositionVector nextPosition;
	private int counter;

    /**
     *
     * @param car is a {@link Car} object instance
     * @param coordFile is a {@link File} object instance
     * @throws IllegalArgumentException
     */
	public PathFollowingStrategy(Car car, File coordFile) throws IllegalArgumentException {
		positionsList = new ArrayList<PositionVector>();
		this.car = car;
		this.initPosition = car.getPosition();

		try (Scanner myReader = new Scanner(coordFile)){
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				String[] dataSplitted = data.split(",");
				int x = Integer.parseInt(dataSplitted[0].trim());
				int y = Integer.parseInt(dataSplitted[1].trim());
				positionsList.add(new PositionVector(x, y));
			}

			if (positionsList != null) {
                setNextPosition();
			}
			else {
				throw new IllegalArgumentException("Path Follower: No coordinates are present");
			}

		} catch (Exception e) {
			throw new IllegalArgumentException("Path Follower: No file present");
		}
	}

    /**
     * Calculates the next move of the car
     *
     * @return the calculated direction
     * @throws NoNextMoveException if no direction was found for a vector
     */
	@Override
	public Direction nextMove() throws NoNextMoveException {
		if (getDistance(car.getPosition().getX(), initPosition.getX()) >= getDistance(nextPosition.getX(), initPosition.getX()) &&
				getDistance(car.getPosition().getY(), initPosition.getY()) >= getDistance(nextPosition.getY(), initPosition.getY())) {

            setNextPosition();
			initPosition = car.getPosition();
		}
		PositionVector vector = getAcceleration();

		for (Direction d : Direction.values()) {
			if (d.vector.equals(vector)) {
				return d;
			}
		}
		throw new NoNextMoveException("For " + this.getClass() + " no direction was found for "+vector);
	}

	private PositionVector getAcceleration() {
		// Accelerations to target
		int xAcceleration = Integer.compare(nextPosition.getX(), car.getPosition().getX());
		int yAcceleration = Integer.compare(nextPosition.getY(), car.getPosition().getY());

		// Accelerate to target directly if velocity is 0
		if(car.getVelocity().equals(Direction.NONE.vector)) return new PositionVector(xAcceleration, yAcceleration);
		int carVelocityX = car.getVelocity().getX();
		int carVelocityY = car.getVelocity().getY();
		int carPositionX = car.getPosition().getX();
		int carPositionY = car.getPosition().getY();

		if (Math.abs(carVelocityX) >= 1 && correctVectorVelocityDirection(carVelocityX, xAcceleration)) {
			if (Math.abs(carVelocityX) > getDistance(nextPosition.getX(), carPositionX)) {

				if (xAcceleration == 0)
					xAcceleration = -carVelocityY;
				else
					xAcceleration = -xAcceleration;

			} else
				xAcceleration = 0;
		}

		if (Math.abs(carVelocityY) >= 1 && correctVectorVelocityDirection(carVelocityY, yAcceleration)) {
			if (Math.abs(carVelocityY) > getDistance(nextPosition.getY(), carPositionY)) {

				if (yAcceleration == 0)
					yAcceleration = -carVelocityY;
				else
					yAcceleration = -yAcceleration;

			} else
				yAcceleration = 0;
		}
		return new PositionVector(xAcceleration, yAcceleration);
	}

	private int getDistance(int targetPosition, int currentPosition) {
		return Math.abs(targetPosition - currentPosition);
	}

	private boolean correctVectorVelocityDirection(int velocity, int acceleration) {
		return velocity * acceleration >= 0;
	}

	private void setNextPosition(){
        if(!(counter >= positionsList.size())) {
            nextPosition = positionsList.get(counter++);
        }
    }
}
