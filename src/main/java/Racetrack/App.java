package Racetrack;
import Racetrack.Exceptions.NoNextMoveException;
import Racetrack.strategy.*;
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

    /**
     * The {@link Map} object instance that stores all strategies of the cars.
     */
    private Map<Car, Config.StrategyType> strategies;

    
    Map<Car, MoveStrategy> moveStrategies;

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

        
        List<String> moveLists = getFilesFromSpecificFolder(new File("src/main/java/Racetrack/movelists"));
        List<String> pathFollowCoordFolder = getFilesFromSpecificFolder(new File("src/main/java/Racetrack/pathfollow"));
        File pathFollowCoordFile = createFile(new File("src/main/java/Racetrack/pathfollow"), pathFollowCoordFolder.get(0));

        moveStrategies = new HashMap<>();

        List<Car> cars = track.getCars();

        for (Car car: cars) {
            if (strategies.get(car) == Config.StrategyType.DO_NOT_MOVE) {
                moveStrategies.put(car, new StrategyDoNothing());
            } else if (strategies.get(car) == Config.StrategyType.PATH_FOLLOW) {
                moveStrategies.put(car, new PathFollowingStrategy(car, pathFollowCoordFile));
            }else if(strategies.get(car) == Config.StrategyType.MOVE_LIST){
                if (trackName.equals("challenge.txt")){
                    if(car.getId() == 'a'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_CHALLENGE.txt")) );
                    }
                    if(car.getId() == 'b'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_CHALLENGE.txt")) );
                    }
                }else if(trackName.equals("oval-anticlock-right.txt")){
                    if(car.getId() == 'a'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_OVAL_ANTICLOCK.txt")) );
                    }
                    if(car.getId() == 'b'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_OVAL_ANTICLOCK.txt")) );
                    }

                }else if(trackName.equals("oval-clock-up.txt")){
                    if(car.getId() == 'a'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_OVAL_UP.txt")) );
                    }
                    if(car.getId() == 'b'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_OVAL_UP.txt")) );
                    }
                    
                }else if(trackName.equals("quarter-mile.txt")){
                    if(car.getId() == 'a'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_QUARTER.txt")) );
                    }
                    if(car.getId() == 'b'){
                        moveStrategies.put(car, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_QUARTER.txt")) );
                    }
                    
                }
            }

            
        }
    }

    private void run() {

        while (game.getWinner() == -1) {
            Car car = track.getCars().get(game.getCurrentCarIndex());

            userTextTerminal.printTrack(track.toString());

            if  (strategies.get(car) == Config.StrategyType.DO_NOT_MOVE) {
                try {
                    game.doCarTurn(moveStrategies.get(car).nextMove());
                } catch (NoNextMoveException e) {
                    System.out.println("JERRY BECHUM DIN SCHEISS IN GRIFF 2");
                }
            } else if (strategies.get(car) == Config.StrategyType.USER) {
                game.doCarTurn(new StrategyUser(userTextTerminal).nextMove());
            } else if (strategies.get(car) == Config.StrategyType.MOVE_LIST) {
                try {
                    game.doCarTurn(moveStrategies.get(car).nextMove());
                } catch (NoNextMoveException e) {
                    System.out.println("JERRY BECHUM DIN SCHEISS IN GRIFF");
                }

            } else if (strategies.get(car) == Config.StrategyType.PATH_FOLLOW) {
                try {
                    game.doCarTurn(moveStrategies.get(car).nextMove());
                } catch (NoNextMoveException e) {
                    System.out.println("JERRY BECHUM DIN SCHEISS IN GRIFF");
                }
            }

            game.switchToNextActiveCar();

            //TODO: For debug reasons
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                System.out.println("COULD NOT SLEEP");
            }
        }


        userTextTerminal.printTrack(track.toString());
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
        } else if (selectedMove.equals("Follow path")) {
            strategy = Config.StrategyType.PATH_FOLLOW;
        }
        try {
            this.strategies.put(car, strategy);
        } catch (NullPointerException e) {
            System.out.println("No strategry selected");
        }
    }

    private List<String> getFilesFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileNames = folder.list();
            return new ArrayList<String>(Arrays.asList(fileNames));
        }
        return new ArrayList<>();
    }

    private File createFile(File folder, String fileName) {
        return new File(folder, fileName);
    }

    private List<String> getMoves() {
        return new ArrayList<String>(Arrays.asList("Do Nothing", "Move list", "User input", "Follow path"));
    }
}
