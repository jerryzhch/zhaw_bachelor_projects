package Racetrack;
import Racetrack.strategy.StrategyDoNothing;
import Racetrack.strategy.StrategyMoveList;
import Racetrack.strategy.StrategyUser;
import Racetrack.userInterface.UserTextTerminal;
//import jdk.internal.jline.Terminal;
import Racetrack.Exceptions.InvalidTrackFormatException;

import java.io.File;
import java.util.*;

import java.io.FileNotFoundException;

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

//    /**
//     * The {@link StrategyDoNothing} object instance.
//     */
//    private StrategyDoNothing strategyDoNothing;
//
//    /**
//     * The {@link StrategyUser} object instance.
//     */
//    private StrategyUser strategyUser;
//
//    /**
//     * The {@link StrategyMoveList} object instance.
//     */
//    private StrategyMoveList strategyMoveList;

    /**
     * The {@link Map} object instance that stores all strategies of the cars.
     */
    private Map<Car, Config.StrategyType> strategies;

    private String trackName;

    public App(UserTextTerminal userTextTerminal) {
        this.userTextTerminal = userTextTerminal;
        strategies = new HashMap<>();
        setup();
        run();
    }

    //TODO: Create a main class for this!
    public static void main(String[] args) {
        App app = new App(new UserTextTerminal());
    }

    private void setup() {
        trackName = trackSelection();

        try {
            track = new Track(new File(new File("tracks"), trackName));
        } catch (FileNotFoundException e) {
            System.out.println("THAT DID NOT WORK");
        } catch (InvalidTrackFormatException e) {
            System.out.println("THAT DID NOT WORK EITHER");
        }

        game = new Game(track);

        for (Car car: track.getCars()) {
            moveSelection(car);
        }
    }

    private void run() {
        //TODO: Create a seperate instance for each car
//        StrategyDoNothing strategyDoNothing = new StrategyDoNothing();
//        StrategyUser strategyUser = new StrategyUser();
//        strategyMoveList = new StrategyMoveList();

        List<String> moveLists = getMoveListsFromSpecificFolder(new File("src/main/java/Racetrack/movelists"));

        while (game.getWinner() == -1) {

            Car car = track.getCars().get(game.getCurrentCarIndex());

            userTextTerminal.printTrack(track.toString());

            if  (strategies.get(car) == Config.StrategyType.DO_NOT_MOVE) {
//                game.doCarTurn(strategyDoNothing.nextMove());
                System.out.println("DO NOT MOVE");
            } else if (strategies.get(car) == Config.StrategyType.USER) {
                game.doCarTurn(new StrategyUser().nextMove());
                System.out.println("USER");
                System.out.println(car.getPosition());
            } else if (strategies.get(car) == Config.StrategyType.MOVE_LIST) {
                //TODO: Wait until MoveLists are available
                System.out.println("MOVE LIST");
            }

            game.switchToNextActiveCar();

            //TODO: For debug reasons
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("COULD NOT SLEEP");
            }
        }

        userTextTerminal.printWinner(""+track.getCars().get(game.getWinner()).getId());
    }

    private String trackSelection() {
        List<String> availableTracks = getFilesFromSpecificFolder(new File("tracks"));
        return userTextTerminal.chooseTrack(availableTracks);
    }

    private void moveSelection(Car car) {
        //TODO: Is this the right way to avaid not initialized error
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
    }

    private void accelerationSelection() {
        List<String> availableAccelerations = getAccelerations();

        String acceleration = userTextTerminal.chooseAcceleration(availableAccelerations);

        if (acceleration.equals("h")) {
            helpMessage();
        } else if (acceleration.equals("t")) {
            //TODO: Print track here and re-call the accelerationSelection method!
        } else if (acceleration.equals("q")) {
            //TODO: Terminate the game without a winner
        }

        switch (Integer.parseInt(acceleration)) {
            case 1:
                System.out.println("AAAAAAAAAAAAAAAAAAAAAAAA");
                break;
            case 9:
                System.out.println("BBBBBBBBBBBBBBBBBBBBBBBBB");
        }

    }

    //TODO: Sind solche querverweise in ordnung?
    private void helpMessage() {
        userTextTerminal.printHelp();
        accelerationSelection();
    }

    private List<String> getFilesFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileNames = folder.list();
            return new ArrayList<String>(Arrays.asList(fileNames));
        }
        return new ArrayList<>();
    }

    private List<String> getMoveListsFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileNames = folder.list();
            return new ArrayList<String>(Arrays.asList(fileNames));
        }
        return new ArrayList<>();
    }

    private List<String> getMoves() {
        return new ArrayList<String>(Arrays.asList("Do Nothing", "Move list", "User input", "Follow path"));
    }

    private List<String> getAccelerations() {
//        return new ArrayList<String>(Arrays.asList("down-left", "down", "down-right", "left", "no acceleration", "right", "up-left", "up", "up-right"));
        return new ArrayList<String>(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "h", "t", "q"));
    }
}
