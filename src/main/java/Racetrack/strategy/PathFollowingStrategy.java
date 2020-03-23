package Racetrack.strategy;

import Racetrack.Car;
import Racetrack.PositionVector;
import Racetrack.PositionVector.Direction;
import Racetrack.exceptions.NoNextMoveException;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Path Following strategy implementation
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class PathFollowingStrategy implements MoveStrategy {
    private List<PositionVector> positionsList;
    private Car car;
    private PositionVector initPosition;
    private PositionVector nextPosition;
    private int counter;

    public PathFollowingStrategy(Car car, File coordinatesFile) throws IllegalArgumentException {
        positionsList = new ArrayList<>();
        this.car = car;
        this.initPosition = car.getPosition();

        try (Scanner myReader = new Scanner(coordinatesFile)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                String[] dataSplit = data.split(",");
                int x = Integer.parseInt(dataSplit[0].trim());
                int y = Integer.parseInt(dataSplit[1].trim());
                positionsList.add(new PositionVector(x, y));
            }

            if (positionsList != null) {
                setNextPosition();
            } else {
                throw new IllegalArgumentException("Path Follower: No coordinates are present");
            }

        } catch (Exception e) {
            throw new IllegalArgumentException("Path Follower: No file present");
        }
    }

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

        throw new NoNextMoveException("For " + this.getClass() + " no direction was found for " + vector);
    }

    private PositionVector getAcceleration() {
        // Accelerations to target
        int xAcceleration = Integer.compare(nextPosition.getX(), car.getPosition().getX());
        int yAcceleration = Integer.compare(nextPosition.getY(), car.getPosition().getY());

        // Accelerate to target directly if velocity is 0
        if (car.getVelocity().equals(Direction.NONE.vector)) return new PositionVector(xAcceleration, yAcceleration);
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

    private void setNextPosition() {
        if (!(counter >= positionsList.size())) {
            nextPosition = positionsList.get(counter++);
        }
    }
}
