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
		carOne = new Car(null);
		carTwo = new Car(null);
	}

	@Test
	void testGetId() {
		assertEquals(carOne.getId(), 'a');
		assertEquals(carTwo.getId(), 'b');
	}

}
