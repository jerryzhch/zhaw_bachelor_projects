package Racetrack.strategy;

import Racetrack.PositionVector.Direction;

public class StrategyDoNothing implements MoveStrategy {
    @Override
    public Direction nextMove() {
        return Direction.NONE;
    }
}