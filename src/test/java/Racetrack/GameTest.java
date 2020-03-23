package Racetrack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

import Racetrack.Game;
import Racetrack.PositionVector;
import Racetrack.Track;
import Racetrack.Exceptions.InvalidTrackFormatException;

public class GameTest{

	List<Car> cars;
	Game game ;

	static Track track;

	@BeforeEach
	public void setupGame() throws FileNotFoundException, InvalidTrackFormatException{

		track = new Track(new File("tracks\\oval-clock-up.txt"));

		this.game = new Game(track);
	}

	@Test 
	public void getCurrentCarIndexTest(){
		assertEquals(0, game.getCurrentCarIndex());
		game.switchToNextActiveCar();
		assertEquals(1, game.getCurrentCarIndex());

	}

	@Test 
	public void getCarIdTest(){
		//assertEquals((char) 'a', game.getCarId(0));
		//game.switchToNextActiveCar();
		//assertEquals((char) 'b', game.getCarId(game.getCurrentCarIndex()));
	}

	@Test 
	public void getCarPositionTest(){
		assertEquals(new PositionVector(8,5), game.getCarPosition(0));
	}

	@Test 
	public void getCarVelocityTest(){
		assertEquals(new PositionVector(0,0),game.getCarVelocity(0));
	}

	@Test 
	public void getWinnerTest(){
		assertEquals(-1, game.getWinner());
	}

	@Test 
	public void calculatePathTest(){
		List<PositionVector> path = new ArrayList<PositionVector>();
		path.add(new PositionVector(0,0));
		path.add(new PositionVector(0,1));
		path.add(new PositionVector(1,2));
		assertEquals(path,game.calculatePath(new PositionVector(0,0),new PositionVector(1,2)));
	}

}