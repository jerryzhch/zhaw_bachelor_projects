package Racetrack;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import Racetrack.Car;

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
		carOne = new Car(new PositionVector(0,0));
		carTwo = new Car(new PositionVector(0,0));
	}

	@Test
	void testGetId() {
		//assertEquals(carOne.getId(), 'm');
		//assertEquals(carTwo.getId(), 'n');
	}
	
	@Test
	void testInitialVelocity() {
		assertEquals(carTwo.getVelocity(), new PositionVector(0,0));
	}

	@Test
	void testInitialPosition() {
		assertEquals(carTwo.getPosition(), new PositionVector(0,0));
	}

}
