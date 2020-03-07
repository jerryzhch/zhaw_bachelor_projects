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

public class GameTest{

    List<Car> cars;
    Game game ;

    @BeforeEach
    public void setupGame() throws FileNotFoundException{
        
        this.cars = new ArrayList<Car>();
        cars.add(new Car());
        cars.add(new Car());

        Track track = new Track(
                new File("tracks\\oval-anticlock-right.txt"));
       
        track.setCars(cars);

        this.game = new Game(track);
    }

    @Test 
    public void getCurrentCarIndexTest(){
        assertEquals(0,game.getCurrentCarIndex());
        game.switchToNextActiveCar();
        assertEquals(1,game.getCurrentCarIndex());

    }

    @Test 
    public void getCarIdTest(){
        assertEquals("a".toCharArray()[0], game.getCarId(0));
        game.switchToNextActiveCar();
        assertEquals("b".toCharArray()[0], game.getCarId(game.getCurrentCarIndex()));
    }

    @Test 
    public void getCarPositionTest(){
        assertEquals(new PositionVector(0,0), game.getCarPosition(0));
    }

    @Test 
    public void getCarVelocityTest(){
        assertEquals(new PositionVector(0,0),game.getCarVelocity(0));
    }

    @Test 
    public void getWinnerTest(){
        assertEquals(-1,game.getWinner());
    }

    @Test 
    public void calculatePathTest(){
        List<PositionVector> path = new ArrayList<PositionVector>();
        path.add(new PositionVector(0,1));
        path.add(new PositionVector(1,2));
        assertEquals(path,game.calculatePath(new PositionVector(0,0),new PositionVector(1,2)));
    }

}