package Racetrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import Racetrack.Exceptions.CarIsCrashedExcepttion;

/**
 * @author Agboola, Jeremiah (agboojer)
 *
 */

@TestMethodOrder(OrderAnnotation.class)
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
    @Order(1)
	void nextPosition() throws CarIsCrashedExcepttion {
		carOne.accelerate(PositionVector.Direction.UP_LEFT);
		assertEquals(carOne.nextPosition(), new PositionVector(-1, -1));
		carOne.accelerate(PositionVector.Direction.DOWN_RIGHT);
		assertEquals(carOne.nextPosition(), new PositionVector(0, 0));
		carOne.accelerate(PositionVector.Direction.RIGHT);
		assertEquals(carOne.nextPosition(), new PositionVector(1, 0));
		

		carTwo.accelerate(PositionVector.Direction.UP);
		assertEquals(carTwo.nextPosition(), new PositionVector(0, -1));
		carTwo.accelerate(PositionVector.Direction.RIGHT);
		assertEquals(carTwo.nextPosition(), new PositionVector(1, -1));
		carTwo.accelerate(PositionVector.Direction.DOWN_LEFT);
		assertEquals(carTwo.nextPosition(), new PositionVector(0, 0));
	}

	@Test
    @Order(2)
	void accelerate() throws CarIsCrashedExcepttion {
		carOne.accelerate(PositionVector.Direction.UP_LEFT);
		assertEquals(carOne.getVelocity(), new PositionVector(0, -1));
		carOne.accelerate(PositionVector.Direction.DOWN);
		assertEquals(carOne.getVelocity(), new PositionVector(0, 0));
		carOne.accelerate(PositionVector.Direction.UP_LEFT);
		assertEquals(carOne.getVelocity(), new PositionVector(-1, -1));
		
		carTwo.accelerate(PositionVector.Direction.NONE);
		assertEquals(carTwo.getVelocity(), new PositionVector(0, 0));
		carTwo.accelerate(PositionVector.Direction.LEFT);
		assertEquals(carTwo.getVelocity(), new PositionVector(-1, 0));
		carTwo.accelerate(PositionVector.Direction.UP_LEFT);
		assertEquals(carTwo.getVelocity(), new PositionVector(-2, -1));
	}

	@Test
    @Order(3)
	void move() throws CarIsCrashedExcepttion {
		carOne.accelerate(PositionVector.Direction.DOWN_RIGHT);
		carOne.move();
		assertEquals(carOne.getPosition(), new PositionVector(0, 0));
		carOne.accelerate(PositionVector.Direction.RIGHT);
		carOne.move();
		assertEquals(carOne.getPosition(), new PositionVector(1, 0));
		
		
		carTwo.accelerate(PositionVector.Direction.LEFT);
		carTwo.move();
		assertEquals(carTwo.getPosition(), new PositionVector(-3, -1));
		carTwo.accelerate(PositionVector.Direction.LEFT);
		carTwo.move();
		assertEquals(carTwo.getPosition(), new PositionVector(-7, -2));
	}
	
	@Test
	void testInitialVelocity() {
		assertEquals(carTwo.getVelocity(), new PositionVector(0,0));
	}

	@Test
	void testInitialPosition() {
		assertEquals(carTwo.getPosition(), new PositionVector(0,0));
	}

	@Test
    @Order(4)
	void isCrashed() {
		assertFalse(carOne.isCrashed());
		assertFalse(carTwo.isCrashed());
		
		carOne.crash();
		assertTrue(carOne.isCrashed());
		
		carTwo.crash();
		assertTrue(carTwo.isCrashed());
		

	}
}
