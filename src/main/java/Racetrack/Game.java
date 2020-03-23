package Racetrack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Racetrack.PositionVector.Direction;

import Racetrack.userInterface.UserTextTerminal;

import Racetrack.Exceptions.CarIsCrashedException;

/**
 * Game controller class, performing all actions to modify the game state.
 * It contains the logic to move the cars, detect if they are crashed
 * and if we have a winner.
 */
public class Game {
    public static final int NO_WINNER = -1;

    private final Track track;
    private final List<Car> cars;

    private Map<Car,Integer> inverseCrosses;

    private int currentCarIdex;

    private int winner;

    private UserTextTerminal terminal;


    /**
     * Constructs the Game Object and creates the cars
     * TODO: think about generating the Carobjects outside this class
     * @param track the track on which the game is played
     */
    public Game(Track track){
        this.track = track;
        this.cars = track.getCars();
        System.out.println(this.cars.size());

        this.winner = NO_WINNER;

        this.terminal = new UserTextTerminal();

        this.inverseCrosses = new HashMap<Car,Integer>();

        for(Car car: cars){
            inverseCrosses.put(car,0);
        }

        this.currentCarIdex = 0;

    }


    /**
     * Return the index of the current active car.
     * Car indexes are zero-based, so the first car is 0, and the last car is getCarCount() - 1.
     * @return The zero-based number of the current car
     */
    public int getCurrentCarIndex() {
        return this.currentCarIdex;
    }

    /**
     * Get the id of the specified car.
     * @param carIndex The zero-based carIndex number
     * @return A char containing the id of the car
     */
    public char getCarId(int carIndex) {
        return cars.get(carIndex).getId();        
    }

    /**
     * Get the position of the specified car.
     * @param carIndex The zero-based carIndex number
     * @return A PositionVector containing the car's current position
     */
    public PositionVector getCarPosition(int carIndex) {
        return track.getCarPos(carIndex); 
    }

    /**
     * Get the velocity of the specified car.
     * @param carIndex The zero-based carIndex number
     * @return A PositionVector containing the car's current velocity
     */
    public PositionVector getCarVelocity(int carIndex) {
        return track.getCarVelocity(carIndex); 
    }

    /**
     * Return the winner of the game. If the game is still in progress, returns NO_WINNER.
     * @return The winning car's index (zero-based, see getCurrentCar()), or NO_WINNER if the game is still in progress
     */
    public int getWinner() {
        //todo
        return winner;
    }

    /**
     * Execute the next turn for the current active car.
     * <p>This method changes the current car's velocity and checks on the path to the next position,
     * if it crashes (car state to crashed) or passes the finish line in the right direction (set winner state).</p>
     * <p>The steps are as follows</p>
     * <ol>
     *   <li>Accelerate the current car</li>
     *   <li>Calculate the path from current (start) to next (end) position
     *       (see {@link Game#calculatePath(PositionVector, PositionVector)})</li>
     *   <li>Verify for each step what space type it hits:
     *      <ul>
     *          <li>TRACK: check for collision with other car (crashed &amp; don't continue), otherwise do nothing</li>
     *          <li>WALL: car did collide with the wall - crashed &amp; don't continue</li>
     *          <li>FINISH_*: car hits the finish line - wins only if it crosses the line in the correct direction</li>
     *      </ul>
     *   </li>
     *   <li>If the car crashed or wins, set its position to the crash/win coordinates</li>
     *   <li>If the car crashed, also detect if there is only one car remaining, remaining car is the winner</li>
     *   <li>Otherwise move the car to the end position</li>
     * </ol>
     * <p>The calling method must check the winner state and decide how to go on. If the winner is different
     * than {@link Game#NO_WINNER}, or the current car is already marked as crashed the method returns immediately.</p>
     *
     * @param acceleration A Direction containing the current cars acceleration vector (-1,0,1) in x and y direction
     *                     for this turn
     */
    public void doCarTurn(Direction acceleration) {

        int carIndex = getCurrentCarIndex();
        Car car  = cars.get(carIndex);

        
        try{
            car.accelerate(acceleration); 
        }catch (CarIsCrashedException e){
            System.out.println("Cant accellerate a crashed car");
        }

        List<PositionVector> carPath = calculatePath(car.getPosition(), car.nextPosition());

        boolean canMove = true;
        for(PositionVector position: carPath){
            if(willCarCrash(carIndex, position)){

                terminal.printCrash(""+car.getId());

                canMove = false;
                car.setPosition(position);
                car.crash();

                List<Integer> aliveCars = new ArrayList<Integer>();
                for(int i = 0; i < cars.size(); i++){
                    if(!cars.get(i).isCrashed()){
                        aliveCars.add(i);
                    }
                }

                if(aliveCars.size() == 1){
                    winner = aliveCars.get(0);
                }

                break;

            }else if(willCarWin(carIndex, position, carPath)){

                canMove = false;
                car.nextPosition();
                winner = carIndex;
            }
        }

        if(canMove){
            try{
                car.move();
            }catch (CarIsCrashedException e){
                System.out.println("Can't move a crashed car");
            }
        }


    }

    /**
     * Switches to the next car who is still in the game. Skips crashed cars.
     */
    public void switchToNextActiveCar() {

        currentCarIdex ++;

        if (currentCarIdex == cars.size()){
            currentCarIdex = 0;
        }

        if(cars.get(currentCarIdex).isCrashed()){
            switchToNextActiveCar();
        }
    }


    /**
     * Returns all of the grid positions in the path between two positions, for use in determining line of sight.
     * Determine the 'pixels/positions' on a raster/grid using Bresenham's line algorithm.
     * (https://de.wikipedia.org/wiki/Bresenham-Algorithmus)
     * Basic steps are
     * - Detect which axis of the distance vector is longer (faster movement)
     * - for each pixel on the 'faster' axis calculate the position on the 'slower' axis.
     * Direction of the movement has to correctly considered
     * @param startPosition Starting position as a PositionVector
     * @param endPosition Ending position as a PositionVector
     * @return Intervening grid positions as a List of PositionVector's, including the starting and ending positions.
     */
    public List<PositionVector> calculatePath(PositionVector startPosition, PositionVector endPosition) {
        
        List<PositionVector> path = new ArrayList<PositionVector>();
        path.add(startPosition);
   
        int diffX = endPosition.getX() - startPosition.getX();
        int diffY = endPosition.getY() - startPosition.getY();
        
        int distX = Math.abs(diffX);
        int distY = Math.abs(diffY);
        
        int dirX = Integer.signum(diffX);
        int dirY = Integer.signum(diffY);
        
        int parallelStepX, parallelStepY;
        int diagonalStepX, diagonalStepY;
        int distanceSlowAxis, distanceFastAxis;

        if (distX > distY) {

            parallelStepX = dirX; 
            parallelStepY = 0; 
            diagonalStepX = dirX; 
            diagonalStepY = dirY;
            distanceSlowAxis = distY;
            distanceFastAxis = distX;

        } else {

            parallelStepX = 0; 
            parallelStepY = dirY; 
            diagonalStepX = dirX; 
            diagonalStepY = dirY;
            distanceSlowAxis = distX;
            distanceFastAxis = distY;
        }

        // initialize path loop
        int x = startPosition.getX();
        int y = startPosition.getY();
        int error = distanceFastAxis/2;

        for (int step = 0; step < distanceFastAxis; step++) {

            error -= distanceSlowAxis; // update error value

            if (error < 0) {

                error += distanceFastAxis; // correct error value to be positive again
                // step into slow direction; diagonal step
                x += diagonalStepX;
                y += diagonalStepY;

            } else {

                // step into fast direction; parallel step
                x += parallelStepX;
                y += parallelStepY;

            }
            path.add(new PositionVector(x,y));

        }
        System.out.println("path: " + path);
        return path;
    }

    /**
     * Does indicate if a car would have a crash with a WALL space or another car at the given position.
     * @param carIndex The zero-based carIndex number
     * @param position A PositionVector of the possible crash position
     * @return A boolean indicator if the car would crash with a WALL or another car.
     */
    public boolean willCarCrash(int carIndex, PositionVector position) {

        System.out.println(position +": "+track.getSpaceType(position));

        if (track.getSpaceType(position) == Config.SpaceType.WALL){

            return true;

        }else{

            for(Car car: cars){
                if(car.getId() != getCarId(carIndex)){
                    if(car.getPosition().equals(position)){
                        return true;
                    }
                }
            }

        }
        return false;
    }

    /**
     * Does indicate if a car would win the game given a position.
     * @param carIndex The zero-based carIndex number
     * @param position A PositionVector of the intendedn destination
     * @return A boolean indicator if the car would win or not
     */
    public boolean willCarWin(int carIndex, PositionVector position, List<PositionVector> path) {
        
        Car car = cars.get(carIndex);

        // check for direction as well base on what type the finish line is,
        // if its down for eg. check that y start is smaller than y end
        
        if (track.getSpaceType(position) == Config.SpaceType.FINISH_UP) {

            if(path.get(0).getY() > position.getY()){ //if the car is traveling upwards
                if( inverseCrosses.get(car) == 0){ //if he never crosses reverse
                    return true;
                } else { //now he can win he if goes right way
                    inverseCrosses.put(car, 0);
                }
            }else{ // if he crosses the line inversly
                inverseCrosses.put(car, 1);
            }

        }else if (track.getSpaceType(position) == Config.SpaceType.FINISH_DOWN) {

            if(path.get(0).getY() < position.getY()){ //if the car is traveling upwards
                if( inverseCrosses.get(car) == 0){ //if he never crosses reverse
                    return true;
                } else { //now he can win he if goes right way
                    inverseCrosses.put(car, 0);
                }
            }else{ // if he crosses the line inversly
                inverseCrosses.put(car, 1);
            }

        }else if (track.getSpaceType(position) == Config.SpaceType.FINISH_LEFT) {

            if(path.get(0).getX() > position.getX()){ //if the car is traveling upwards
                if( inverseCrosses.get(car) == 0){ //if he never crosses reverse
                    return true;
                } else { //now he can win he if goes right way
                    inverseCrosses.put(car, 0);
                }
            }else{ // if he crosses the line inversly
                inverseCrosses.put(car, 1);
            }

        }else if (track.getSpaceType(position) == Config.SpaceType.FINISH_RIGHT) {

            if(path.get(0).getX() < position.getX() && path.get(path.size()-1).getX() >= position.getX()){ //if the car is traveling upwards
                System.out.println("Passed Right");
                return true;
                /*
                if( inverseCrosses.get(car) == 0){ //if he never crosses reverse
                    return true;
                } else { //now he can win he if goes right way
                    inverseCrosses.put(car, 0);
                }*/
            }else{ // if he crosses the line inversly
                inverseCrosses.put(car, 1);
            }

        }  

        return false;   
    
    }

}
