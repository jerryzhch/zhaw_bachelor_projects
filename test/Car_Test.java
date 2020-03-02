import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import ch.zhaw.pm2.racetrack.Car;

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
	
	@Test
	void testGetId() {
		assertEquals(carOne.getId(), 'a');
		assertEquals(carTwo.getId(), 'b');
	}

}