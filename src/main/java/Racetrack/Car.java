package Racetrack;

import Racetrack.exceptions.CarIsCrashedException;
import Racetrack.PositionVector.Direction;

/**
 * Class representing a car on the racetrack.
 * Uses {@link PositionVector} to store current position on the track grid and current velocity vector.
 * Each car has an identifier character which represents the car on the race track board.
 * Also keeps the state, if the car is crashed (not active anymore). The state can not be changed back to uncrashed.
 * The velocity is changed by providing an acceleration vector.
 * The car is able to calculate the endpoint of its next position and on request moves to it.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class Car {
	private static int numberId = 1;
	private char id;
	private PositionVector position;
	private PositionVector velocity;
	private boolean isCrashed;

    /**
     * Creates a car instance with the given {@code position}
     *
     * @param position The {@link PositionVector} object instance.
     */
	public Car(PositionVector position) {
		id = getCarIdFromNumber(numberId);
		velocity = new PositionVector(0,0);
		this.position = position;
		numberId++;
	}

	public PositionVector nextPosition(){
		return PositionVector.add(position, velocity);
	}

    /**
     * Calculates the new velocity of the car
     *
     * @param d The {@link Direction} object instance
     * @throws CarIsCrashedException if car hits the wall or another car
     */
	public void accelerate(Direction d) throws CarIsCrashedException{
		if (!isCrashed) velocity = PositionVector.add(velocity, d.vector);
		else throw new CarIsCrashedException("Car " + this.getId() +" has crashed");
	}

    /**
     * Moves the care to the next position on the racetrack
     *
     * @throws CarIsCrashedException if car hits the wall or another car
     */
	public void move() throws CarIsCrashedException{
		if(!isCrashed) position = nextPosition();
		else throw new CarIsCrashedException("Car " + this.getId() +" has crashed");
	}

	public void crash(){
		isCrashed = true;
	}

	public boolean isCrashed(){return isCrashed;}

	private static char getCarIdFromNumber(int i) {
		if (i > 0 && i < 27) return (char)(i + 96);
		else return '?';
	}

	public char getId() {
		return id;
	}

	public PositionVector getPosition() {
		return position;
	}

	public PositionVector getVelocity(){
		return velocity;
	}

	public void setPosition(PositionVector pos){
		position = pos;
	}

}
