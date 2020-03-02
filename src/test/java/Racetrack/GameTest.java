package test.java.Racetrack;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import main.java.Racetrack.Car;
import main.java.Racetrack.Game;
import main.java.Racetrack.PositionVector;

public class GameTest{

    List<Car> cars;
    Game game ;

    @Before
    void setupGame() {
        this.cars = new ArrayList<Cars>();
        
        this.game =  new Game(null,cars);
    }

    @Test 
    void getCurrentCarIndexTest(){
        assertEquals(0,game.getCurrentCarIndex());
        game.switchToNextActiveCar();
        assertEquals(1,game.getCurrentCarIndex());

    }

    @Test 
    void getCarIdTest(){
        assertEquals("a",game.getCarId(cars.get(0)));
        game.switchToNextActiveCar();
        assertEquals("b",game.getCurrentCarIndex());
    }

    @Test 
    void getCarPositionTest(){
        assertEquals(new PositionVector(0,0), game.getCarPosition(cars.get(0)));
    }

    @Test 
    void getCarVelocityTest(){
        assertEquals(new PositionVector(0,0),game.getCarVelocity(cars.get(0) ));
    }

    @Test 
    void getWinnerTest(){
        assertEquals(-1,game.getCarVgetWinnerelocity());
    }

    @Test 
    void calculatePathTest(){
        assertEquals(new List<PositionVector>(),game.calculatePath(new PositionVector(0,0),new PositionVector(1,1)));
    }

}