package Racetrack.strategy;

import static Racetrack.PositionVector.Direction;

import Racetrack.exceptions.NoNextMoveException;

public interface MoveStrategy {
    public Direction nextMove() throws NoNextMoveException;
}
