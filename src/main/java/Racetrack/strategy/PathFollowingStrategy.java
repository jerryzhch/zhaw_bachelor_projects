package Racetrack.strategy;

import java.io.File; // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner; // Import the Scanner class to read text files

import Racetrack.PositionVector;

/**
 * PathFollowing
 */
public class PathFollowingStrategy {
    public static void main(String[] args) {
        ArrayList<PositionVector> pointsList = new ArrayList<PositionVector>();
      try {
        File myObj = new File("C:\\Users\\jerry\\Desktop\\filename.txt");
        Scanner myReader = new Scanner(myObj);
        while (myReader.hasNextLine()) {
          String data = myReader.nextLine();
          String[] dataSplitted = data.split(" ");
          int x = Integer.parseInt(dataSplitted[0]);
          System.out.println(x);
          // System.out.println(y);
          // pointsList.add(new PositionVector(x, y));
        }
        myReader.close();
      } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
      }
      // System.err.println(pointsList);
    }

    // Get points from file

    // Get start point of car

    // Check each point for validity

    public List<PositionVector> getPositionsBetween(PositionVector startVec, PositionVector endVec) {
      List<PositionVector> positions = new ArrayList<>();

      int deltaX = endVec.getX() - startVec.getX();
      int deltaY = endVec.getY() - startVec.getY();

      int distX = Math.abs(deltaX);
      int distY = Math.abs(deltaY);

      int dirX = Integer.signum(deltaX);
      int dirY = Integer.signum(deltaY);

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

      int x = startVec.getX();
      int y = startVec.getY();

      int error = distanceFastAxis / 2;
      for (int step = 0; step < distanceFastAxis; ++step) {
          error -= distanceSlowAxis;
          if (error < 0) {
              error += distanceFastAxis;
              x += diagonalStepX;
              y += diagonalStepY;
          } else {
              x += parallelStepX;
              y += parallelStepY;
          }
          positions.add(new PositionVector(x, y));
      }

      return positions;
  }

  public boolean crashAhead(){
    // TODO
    return false;
  }
}