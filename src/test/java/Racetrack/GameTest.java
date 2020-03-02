package ch.zhaw.pm2;

import ch.zhaw.pm2.racetrack.Game;
import ch.zhaw.pm2.racetrack.PositionVector;

public class GameTest{

    List<Car> cars;
    Game game ;

    @Before
    public setupGame() {
        this.cars = new ArrayList<Cars>();
        
        this.game =  new Game(null,cars);
    }

    @Test 
    public getCurrentCarIndexTest(){
        assertEquals(0,game.getCurrentCarIndex());
        game.switchToNextActiveCar();
        assertEquals(1,game.getCurrentCarIndex());

    }

    @Test 
    public getCarIdTest(){
        assertEquals("a",game.getCarId(cars.get(0)));
        game.switchToNextActiveCar();
        assertEquals("b",game.getCurrentCarIndex());
    }

    @Test 
    public getCarPositionTest(){
        assertEquals(new PositionVector(0,0), game.getCarPosition(cars.get(0)));
    }

    @Test 
    public getCarVelocityTest(){
        assertEquals(new PositionVector(0,0),game.getCarVelocity(cars.get(0) ));
    }

    @Test 
    public getWinnerTest(){
        assertEquals(-1,game.getCarVgetWinnerelocity());
    }

    @Test 
    public calculatePathTest(){
        assertEquals(new List<PositionVector>(),game.calculatePath(new PositionVector(0,0),new PositionVector(1,1)));
    }

}