package Racetrack;
import Racetrack.exceptions.NoNextMoveException;
import Racetrack.strategy.*;
import Racetrack.userInterface.UserTextTerminal;
import Racetrack.exceptions.InvalidTrackFormatException;

import java.io.File;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The App class coordinates all the operations in the setup and run phase
 *
 * @author: Egolf, Marc (egolfmar)
 */
public class App {

    private UserTextTerminal userTextTerminal;
    private Track track;
    private Game game;
    private Map<Car, Config.StrategyType> strategies;
    private Map<Car, MoveStrategy> moveStrategies;
    private String trackName;

    public App(UserTextTerminal userTextTerminal) {
        this.userTextTerminal = userTextTerminal;
        this.strategies = new HashMap<>();
        setupGame();
        try {
            runGame();
        } catch (NoNextMoveException e) {
           System.out.println(String.format(this.getClass() + "reports following error: %E", e));
        }
    }

    //TODO: Create a main class for this!
    public static void main(String[] args) {
        App app = new App(new UserTextTerminal());
    }

    private void setupGame() {
        trackName = selectTrack();
        moveStrategies = new HashMap<>();

        try {
            track = new Track(new File(new File("tracks"), trackName));
        } catch (FileNotFoundException | InvalidTrackFormatException e) {
            System.out.println("ERROR: " + e);
        }

        game = new Game(track);

        for (Car car: track.getCars()) {
            selectStrategy(car);
            createStrategy(car);
        }
    }

    private void runGame() throws NoNextMoveException {
        while (game.getWinner() == -1) {
            Car currentCar = track.getCars().get(game.getCurrentCarIndex());

            userTextTerminal.printTrack(track.toString());

            if (strategies.get(currentCar) == Config.StrategyType.DO_NOT_MOVE) {
                game.doCarTurn(moveStrategies.get(currentCar).nextMove());
            } else if (strategies.get(currentCar) == Config.StrategyType.USER) {
                game.doCarTurn(new StrategyUser(userTextTerminal).nextMove());
            } else if (strategies.get(currentCar) == Config.StrategyType.MOVE_LIST) {
                game.doCarTurn(moveStrategies.get(currentCar).nextMove());
            } else if (strategies.get(currentCar) == Config.StrategyType.PATH_FOLLOW) {
                game.doCarTurn(moveStrategies.get(currentCar).nextMove());
            }

            game.switchToNextActiveCar();

            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                System.out.println(this.getClass() + "reports following error:" + e);
            }
        }

        userTextTerminal.printTrack(track.toString());
        userTextTerminal.printWinner(""+track.getCars().get(game.getWinner()).getId());
    }

    private String selectTrack() {
        List<String> availableTracks = getFilesFromSpecificFolder(new File("tracks"));
        return userTextTerminal.chooseTrack(availableTracks);
    }

    private void selectStrategy(Car car) {
        //TODO: Is this the right way to avaid not initialized error
        Config.StrategyType strategy = Config.StrategyType.NOTHING;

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
            System.out.println(this.getClass() + "reports following error:" + e);
        }
    }

    private void createStrategy(Car currentCar) {
        if (strategies.get(currentCar) == Config.StrategyType.DO_NOT_MOVE) {
            moveStrategies.put(currentCar, new StrategyDoNothing());
        } else if (strategies.get(currentCar) == Config.StrategyType.PATH_FOLLOW) {
            moveStrategies.put(currentCar, new PathFollowingStrategy(currentCar, new File("src/main/java/Racetrack/pathFollower/PATH_COORDINATES.txt")) );
        } else if(strategies.get(currentCar) == Config.StrategyType.MOVE_LIST){
            if (trackName.equals("challenge.txt")){
                if(currentCar.getId() == 'a'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_CHALLENGE.txt")) );
                }
                if(currentCar.getId() == 'b'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_CHALLENGE.txt")) );
                }

            } else if(trackName.equals("oval-anticlock-right.txt")){
                if(currentCar.getId() == 'a'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_OVAL_ANTICLOCK.txt")) );
                }
                if(currentCar.getId() == 'b'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_OVAL_ANTICLOCK.txt")) );
                }

            } else if(trackName.equals("oval-clock-up.txt")){
                if(currentCar.getId() == 'a'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_OVAL_UP.txt")) );
                }
                if(currentCar.getId() == 'b'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_OVAL_UP.txt")) );
                }

            } else if(trackName.equals("quarter-mile.txt")){
                if(currentCar.getId() == 'a'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_A_QUARTER.txt")) );
                }
                if(currentCar.getId() == 'b'){
                    moveStrategies.put(currentCar, new StrategyMoveList(new File("src/main/java/Racetrack/movelists/CAR_B_QUARTER.txt")) );
                }
            }
        }
    }

    private List<String> getFilesFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileNames = folder.list();
            return new ArrayList<>(Arrays.asList(fileNames));
        }
        return new ArrayList<>();
    }

    private List<String> getMoves() {
        return new ArrayList<>(Arrays.asList("Do Nothing", "Move list", "User input", "Follow path"));
    }
}
