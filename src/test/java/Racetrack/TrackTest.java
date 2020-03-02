package test.java.Racetrack;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Racetrack.Config.SpaceType;
import main.java.Racetrack.PositionVector;
import main.java.Racetrack.Track;

class TrackTest {
    
    Track track;

    @BeforeEach
    void setUp() throws Exception {
	this.track = new Track(
		    new File("C:\\Users\\lulu\\Desktop\\IT19tb_ZH-PM2-Gruppe10-Racetrack\\tracks\\oval-clock-up.txt"));
    }

    @Test
    void testTrack() {
	fail("Not yet implemented"); // TODO
    }

    @Test
    void testGetSpaceType() {
	assertAll(assertEquals(SpaceType.WALL, track.getSpaceType(new PositionVector(1,1))));
    }

    @Test
    void testGetCarCount() {
	assertEquals(2, track.getCarCount());
    }

    @Test
    void testGetCarId() {	
	assertAll(assertEquals('a', track.getCarId(0)), assertEquals('b', track.getCarId(1)));
    }

    @Test
    void testGetCarPos() {
	assertAll(assertEquals(8, track.getCarPos(0).getX()), assertEquals(5, track.getCarPos(0).getY()));
    }

    @Test
    void testGetCarVelocity() {
	fail("Not yet implemented"); // TODO
    }

    @Test
    void testGetStartLineSymbol() {
	assertEquals('^', track.getStartLineSymbol());
    }

    @Test
    void testGetStartLinePosition() {
	fail("Not yet implemented"); // TODO
    }

    @Test
    void testGetStartPositions() {
	fail("Not yet implemented"); // TODO
    }
}
