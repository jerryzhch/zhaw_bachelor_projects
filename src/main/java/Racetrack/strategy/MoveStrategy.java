package Racetrack.strategy;

import static Racetrack.PositionVector.Direction;

public interface MoveStrategy {
    public Direction nextMove();
}
