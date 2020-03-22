package Racetrack;

import Racetrack.Exceptions.CarIsCrashedExcepttion;
import Racetrack.PositionVector.Direction;

/**
 * @author: Agboola, Jeremiah (agboojer)
 * Class representing a car on the racetrack.
 * Uses {@link PositionVector} to store current position on the track grid and current velocity vector.
 * Each car has an identifier character which represents the car on the race track board.
 * Also keeps the state, if the car is crashed (not active anymore). The state can not be changed back to uncrashed.
 * The velocity is changed by providing an acceleration vector.
 * The car is able to calculate the endpoint of its next position and on request moves to it.
 */
public class Car {
	private static int numberId = 1;
	private char id;
	private PositionVector position;
	private PositionVector velocity;
	private boolean isCrashed;

	public Car(PositionVector position) {
		id = getCarIdFromNumber(numberId);
		velocity = new PositionVector(0,0);
		this.position = position;
		numberId++;
	}

	public PositionVector nextPosition(){
		return PositionVector.add(position, velocity);
	}

	public void accelerate(Direction d) throws CarIsCrashedExcepttion{
		if (!isCrashed) velocity = PositionVector.add(velocity, d.vector);
		else throw new CarIsCrashedExcepttion("Car " + this.getId() +" has crashed");
	}

	public void move() throws CarIsCrashedExcepttion{
		if(!isCrashed) {
			position = nextPosition();
		}
		else throw new CarIsCrashedExcepttion("Car " + this.getId() +" has crashed");
	}

	public void crash(){
		isCrashed = true;
	}

	public boolean isCrashed(){return isCrashed;}

	private static char getCarIdFromNumber(int i) {
		if (i > 0 && i < 27) {
			System.out.println((char)(i + 96));
			return (char)(i + 96);
		}
		else {
			return '?';
		}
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

}
