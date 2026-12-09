package Racetrack.strategy;

import Racetrack.PositionVector.Direction;
import Racetrack.userInterface.UserTextTerminal;

/**
 * The StrategyUser class is a move strategy that is based on user input
 *
 * @author Tirabassi, Luca (tirabluc)
 */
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
