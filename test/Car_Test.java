import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ch.zhaw.pm2.racetrack.Car;
import ch.zhaw.pm2.racetrack.PositionVector;

/**
 * @author Agboola, Jeremiah (agboojer)
 *
 */
class CarTest {

	static Car carOne;
	static Car carTwo;
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUp() throws Exception {
		carOne = new Car();
		carTwo = new Car();
	}

	/**
	 * Test method for {@link ch.zhaw.pm2.racetrack.Car#nextPosition()}.
	 */
	@Test
	void testNextPosition() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link ch.zhaw.pm2.racetrack.Car#accelerate(ch.zhaw.pm2.racetrack.PositionVector.Direction)}.
	 */
	@Test
	void testAccelerate() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link ch.zhaw.pm2.racetrack.Car#move()}.
	 */
	@Test
	void testMove() {
		fail("Not yet implemented");
	}

	/**
	 * Test method for {@link ch.zhaw.pm2.racetrack.Car#crash()}.
	 */
	@Test
	void testCrash() {
		fail("Not yet implemented");
	}
	/**
	 * Test method for {@link ch.zhaw.pm2.racetrack.Car#getId()}.
	 */
	@Test
	void testGetId() {
		assertEquals(carOne.getId(), 'a');
		assertEquals(carTwo.getId(), 'b');
	}

}
