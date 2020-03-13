package Racetrack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Racetrack.Config.SpaceType;

class TrackTest {

	static Track track;

	@BeforeAll
	static void setUp() throws Exception {
		track = new Track(new File("tracks\\oval-clock-up.txt"));

	}

	@Test
	void testGetSpaceType() {
		assertEquals(SpaceType.WALL, track.getSpaceType(new PositionVector(1, 1)));
		assertEquals(SpaceType.FINISH_UP, track.getSpaceType(new PositionVector(6, 6)));
		assertEquals(SpaceType.TRACK, track.getSpaceType(new PositionVector(8, 7)));
	}

	@Test
	void testGetCarCount() {
		assertEquals(2, track.getCarCount());
	}

	@Test
	void testGetCarId() {
		//assertEquals('a', track.getCarId(0));
		//assertEquals('b', track.getCarId(1));
	}

	@Test
	void testGetCarPos() {
		assertEquals(8, track.getCarPos(0).getX());
		assertEquals(5, track.getCarPos(0).getY());
	}

	@Test
	void testGetCarVelocity() {
		assertEquals(track.getCarVelocity(0), new PositionVector());
		assertEquals(track.getCarVelocity(1), new PositionVector());
	}

	@Test
	void testGetStartLineSymbol() {
		assertEquals('^', track.getFinishLineSymbol());
	}

	@Test
	void testGetFinishLinePosition() {
		ArrayList<PositionVector> finishLinePosition = track.getFinishLinePosition();

		PositionVector linePos1 = new PositionVector(5, 6);
		PositionVector linePos2 = new PositionVector(6, 6);
		PositionVector linePos3 = new PositionVector(7, 6);
		PositionVector linePos4 = new PositionVector(8, 6);
		PositionVector linePos5 = new PositionVector(9, 6);
		PositionVector linePos6 = new PositionVector(10, 6);
		PositionVector linePos7 = new PositionVector(11, 6);
		PositionVector linePos8 = new PositionVector(12, 6);
		PositionVector linePos9 = new PositionVector(13, 6);
		PositionVector linePos10 = new PositionVector(14, 6);

		assertEquals(10, finishLinePosition.size());
		assertEquals(linePos1, finishLinePosition.get(0));
		assertEquals(linePos2, finishLinePosition.get(1));
		assertEquals(linePos3, finishLinePosition.get(2));
		assertEquals(linePos4, finishLinePosition.get(3));
		assertEquals(linePos5, finishLinePosition.get(4));
		assertEquals(linePos6, finishLinePosition.get(5));
		assertEquals(linePos7, finishLinePosition.get(6));
		assertEquals(linePos8, finishLinePosition.get(7));
		assertEquals(linePos9, finishLinePosition.get(8));
		assertEquals(linePos10, finishLinePosition.get(9));
	}

	@Test
	void testGetStartPositions() {
		PositionVector linePos1 = new PositionVector(8, 5);
		PositionVector linePos2 = new PositionVector(12, 5);
		ArrayList<PositionVector> startPositions = track.getStartPositions();

		assertEquals(2, startPositions.size());
		assertEquals(linePos1, startPositions.get(0));
		assertEquals(linePos2, startPositions.get(1));
	}
}
