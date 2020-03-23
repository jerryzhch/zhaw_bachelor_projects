package Racetrack.strategy;

import Racetrack.PositionVector;
import Racetrack.PositionVector.Direction;
import Racetrack.userInterface.UserTextTerminal;
public class StrategyUser implements MoveStrategy {

    private UserTextTerminal terminal;

    public StrategyUser(){
        this.terminal = new UserTextTerminal();
    }

    @Override
    public Direction nextMove() {
        return terminal.askAcceleration();
    }

}