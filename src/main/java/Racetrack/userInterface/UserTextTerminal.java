package Racetrack.userInterface;

import Racetrack.PositionVector.Direction;

import java.util.List;

import Racetrack.Car;
import org.beryx.textio.TextIO;
import org.beryx.textio.TextIoFactory;
import org.beryx.textio.TextTerminal;

/**
 * The UserTextTerminal class takes care of all inputs from the player and formats the output to the player.
 *
 * @author: Egolf, Marc (egolfmar)
 */
public class UserTextTerminal {

    /**
     * The {@link TextIO} object instance.
     */
    private final TextIO textIO;

    /**
     * The {@link TextTerminal} object instance.
     */
    //TODO: What does this kind of warning mean?
    private final TextTerminal textTerminal;

    public UserTextTerminal() {
        textIO = TextIoFactory.getTextIO();
        textTerminal = textIO.getTextTerminal();
    }

    public String chooseTrack(List<String> availableTracks) {
        return textIO.newStringInputReader()
            .withNumberedPossibleValues(availableTracks)
            .read("Select a track file:");
    }

    public String chooseStrategy(Car car, List<String> availableMoves) {
        return textIO.newStringInputReader()
            .withNumberedPossibleValues(availableMoves)
            .read("Select strategy for car (" + car.getId() + "):");
    }

    public Direction askAcceleration() {
        return getEnumValue(textIO, Direction.class, "How should the car move?");
    }

    public String chooseAcceleration(List<String> availableAccelleration) {
        return textIO.newStringInputReader()
            .withInlinePossibleValues(availableAccelleration)
            .read("Select an acceleration direction (h for help)");
    }

    public void printTrack(String track){
        textTerminal.println(track);
    }

    public void printCrash(String carName){
        textTerminal.println("Car " +carName+ " crashed!" );
    }

    public void printWinner(String carName){
        textTerminal.println("Car " +carName+ " has Won!" );
    }

    public void printHelp() {
        textTerminal.println("7 8 9 7=up-left 8=up 9=up-right");
        textTerminal.println("4 5 6 4=left 5=no acceleration 6=right");
        textTerminal.println("1 2 3 1=down-left 2=down 3=down-right");
        textTerminal.println("");
        textTerminal.println("h for help");
        textTerminal.println("t for track");
        textTerminal.println("q for quit");
    }

    /*
     * Prompt the user with a string to choose one option off the Enum
     */
    private <T extends Enum<T>> T getEnumValue(TextIO textIO, Class<T> Directions, String prompt) {
        return textIO.newEnumInputReader(Directions).read(prompt);
    }

}
