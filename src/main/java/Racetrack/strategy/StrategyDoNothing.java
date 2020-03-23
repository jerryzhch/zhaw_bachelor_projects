package Racetrack.strategy;

import Racetrack.PositionVector.Direction;

/**
 * The StrategyDoNoting class is a move strategy that does not move the car at all
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class StrategyDoNothing implements MoveStrategy {
    @Override
    public Direction nextMove() {
        return Direction.NONE;
    }
}
