package Racetrack;
import Racetrack.userInterface.UserTextTerminal;
import Racetrack.Track;

import java.io.File;
import java.util.*;

import java.io.FileNotFoundException;
import Racetrack.Exceptions.InvalidTrackFormatException;
/**
 * The App class coordinates all the operations in the setup and run phase
 *
 * @author: Egolf, Marc (egolfmar)
 */
public class App {

    /**
     * The {@link UserTextTerminal} object instance.
     */
    private UserTextTerminal userTextTerminal;

    /**
     * The {@link Track} object instance.
     */
    private Track track;

    /**
     * The {@link Game} object instance.
     */
    private Game game;

    /**
     * The {@link Map} object instance that stores all strategies of the cars.
     */
    private Map<Car, Config.StrategyType> strategies;

    public App(UserTextTerminal userTextTerminal) {
        this.userTextTerminal = userTextTerminal;
        strategies = new HashMap<>();
        setup();
    }

    //TODO: Create a main class for this!
    public static void main(String[] args) {
        App app = new App(new UserTextTerminal());
    }

    private void setup() {
        String trackName = trackSelection();

        try {
            track = new Track(new File(new File("tracks"), trackName));
        } catch (FileNotFoundException e) {
            System.out.println("THAT DID NOT WORK");
        }catch (InvalidTrackFormatException e) {
            System.out.println("THAT DID NOT WORK INVALID TRACK");
        }

        game = new Game(track);

        for (Car car: track.getCars()) {
            moveSelection(car);
        }
    }

    private void run() {
        while (game.getWinner() == -1) {
            Car car = track.getCars().get(game.getCurrentCarIndex());
        }
    }

    //TODO: Maybe return string here
    private String trackSelection() {
        List<String> availableTracks = getFilesFromSpecificFolder(new File("tracks"));
        String selectedTrack = userTextTerminal.chooseTrack(availableTracks);

        return selectedTrack;
    }

    private void moveSelection(Car car) {
        //TODO: Is this the right way to avaid not initialized errot
        Config.StrategyType strategy = null;

        List<String> availableMoves = getMoves();
        String selectedMove = userTextTerminal.chooseStrategy(car, availableMoves);

        if (selectedMove.equals("Do Nothing")) {
            strategy = Config.StrategyType.DO_NOT_MOVE;
        } else if (selectedMove.equals("Move list")) {
            strategy = Config.StrategyType.MOVE_LIST;
        } else if (selectedMove.equals("User input")) {
            strategy = Config.StrategyType.USER;
        }

        try {
            this.strategies.put(car, strategy);
        } catch (NullPointerException e) {
            System.out.println("No strategry selected");
        }

        //TODO: Delete if we decide to use else if!
//        switch (selectedMove) {
//            case "Do Nothing":
//                strategy = Config.StrategyType.DO_NOT_MOVE;
//                strategies.put(car, strategy);
//                break;
//            case "Move list":
//                strategy = Config.StrategyType.MOVE_LIST;
//                strategies.put(car, strategy);
//                break;
//            case "User input":
//                strategy = Config.StrategyType.USER;
//                strategies.put(car, strategy);
//                break;
//        }
    }

    private List<String> getFilesFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileNames = folder.list();
            return new ArrayList<String>(Arrays.asList(fileNames));
        }
        return new ArrayList<>();
    }

    private List<String> getMoves() {
        return new ArrayList<String>(Arrays.asList("Do Nothing", "Move list", "User input", "Follow path"));
    }
}
