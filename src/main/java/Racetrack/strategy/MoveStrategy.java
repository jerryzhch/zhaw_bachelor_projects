package Racetrack.strategy;

import static Racetrack.PositionVector.Direction;

import Racetrack.Exceptions.NoNextMoveException;

public interface MoveStrategy {
    public Direction nextMove() throws NoNextMoveException;
}
