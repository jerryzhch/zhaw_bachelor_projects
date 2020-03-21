package Racetrack.userInterface;

import java.util.List;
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
        String trackName = textIO.newStringInputReader()
            .withNumberedPossibleValues(availableTracks)
            .read("Select a track file:");
        return trackName;
    }
}
