package Racetrack.strategy;

import Racetrack.PositionVector;
import Racetrack.PositionVector.Direction;
import Racetrack.userInterface.UserTextTerminal;
public class StrategyUser implements MoveStrategy {

    private UserTextTerminal userTextTerminal;

    public StrategyUser(UserTextTerminal userTextTerminal){
        this.userTextTerminal = userTextTerminal;
    }

    @Override
    public Direction nextMove() {
        return userTextTerminal.askAcceleration();
    }

}
