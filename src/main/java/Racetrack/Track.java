package Racetrack;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Racetrack.Config.SpaceType;

/**
 * This class represents the racetrack board.
 *
 * <p>
 * The racetrack board consists of a rectangular grid of 'width' columns and
 * 'height' rows. The zero point of he grid is at the top left. The x-axis
 * points to the right and the y-axis points downwards.
 * </p>
 * <p>
 * Positions on the track grid are specified using {@link PositionVector}
 * objects. These are vectors containing an x/y coordinate pair, pointing from
 * the zero-point (top-left) to the addressed space in the grid.
 * </p>
 *
 * <p>
 * Each position in the grid represents a space which can hold an enum object of
 * type {@link SpaceType}.<br>
 * Possible Space types are:
 * <ul>
 * <li>WALL : road boundary or off track space</li>
 * <li>TRACK: road or open track space</li>
 * <li>FINISH_LEFT, FINISH_RIGHT, FINISH_UP, FINISH_DOWN : finish line spaces
 * which have to be crossed in the indicated direction to winn the race.</li>
 * </ul>
 * <p>
 * Beside the board the track contains the list of cars, with their current
 * state (position, velocity, crashed,...)
 * </p>
 *
 * <p>
 * At initialization the track grid data is read from the given track file. The
 * track data must be a rectangular block of text. Empty lines at the start are
 * ignored. Processing stops at the first empty line following a non-empty line,
 * or at the end of the file.
 * </p>
 * <p>
 * Characters in the line represent SpaceTypes. The mapping of the Characters is
 * as follows:
 * <ul>
 * <li>WALL : '#'</li>
 * <li>TRACK: ' '</li>
 * <li>FINISH_LEFT : '&lt;'</li>
 * <li>FINISH_RIGHT: '&gt;'</li>
 * <li>FINISH_UP : '^;'</li>
 * <li>FINISH_DOWN: 'v'</li>
 * <li>Any other character indicates the starting position of a car.<br>
 * The character acts as the id for the car and must be unique.<br>
 * There are 1 to {@link Config#MAX_CARS} allowed.</li>
 * </ul>
 * </p>
 * <p>
 * All lines must have the same length, used to initialize the grid width).
 * Beginning empty lines are skipped. The the tracks ends with the first empty
 * line or the file end.<br>
 * An {@link InvalidTrackFormatException} is thrown, if
 * <ul>
 * <li>not all track lines have the same length</li>
 * <li>the file contains no track lines (grid height is 0)</li>
 * <li>the file contains more than {@link Config#MAX_CARS} cars</li>
 * </ul>
 *
 * <p>
 * The Track can return a String representing the current state of the race
 * (including car positons)
 * </p>
 */
public class Track {
	private char[][] grid;
	private final int width;
	private final int height;
	private ArrayList<Car> cars;
	private final ArrayList<PositionVector> finishLinePosition;
	private final ArrayList<PositionVector> startPositions;
	private char finishLineSymbol;

	/**
	 * Initialize a Track from the given track file.
	 *
	 * @param trackFile Reference to a file containing the track data
	 * @throws FileNotFoundException       if the given track file could not be
	 *                                     found
	 * @throws InvalidTrackFormatException if the track file contains invalid data
	 *                                     (no tracklines, no
	 */
	public Track(File trackFile) throws FileNotFoundException// , InvalidTrackFormatException
	{
		if (trackFile == null) {
			throw new IllegalArgumentException("Trackfile cannot be null.");
		}
		this.finishLineSymbol = '^';
		this.finishLinePosition = new ArrayList<PositionVector>();
		this.startPositions = new ArrayList<PositionVector>();
		this.cars = new ArrayList<Car>();

		if (!trackFile.isFile() || !trackFile.canRead()) {
			throw new FileNotFoundException(trackFile.getName());
		}

		Scanner trackReader = new Scanner(trackFile);
		List<String> mapList = new ArrayList<String>();

		while (trackReader.hasNextLine()) {
			mapList.add(trackReader.nextLine());
		}
		trackReader.close();

		int biggestWidth = 0;
		this.grid = new char[mapList.size()][];
		for (int i = 0; i < mapList.size(); i++) {
			this.grid[i] = mapList.get(i).toCharArray();
			if (mapList.get(i).length() > biggestWidth) {
				biggestWidth = mapList.get(i).length();
			}
		}

		this.width = this.grid[0].length;
		this.height = mapList.size();

		if (!checkIfTrackContentIsValid()) {
			// throw new InvalidTrackFormatException;
			throw new IllegalArgumentException("Trackfile content invalid.");
		}

		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				char currentPos = grid[y][x];

				if (Config.SpaceType.isSpaceType(currentPos)) {
					switch (Config.SpaceType.valueOf(currentPos)) {
					case FINISH_UP:
					case FINISH_DOWN:
					case FINISH_LEFT:
					case FINISH_RIGHT:
						this.finishLinePosition.add(new PositionVector(x, y));
						this.finishLineSymbol = currentPos;
						break;
					case TRACK:
						break;
					case WALL:
						break;
					default:
						break;
					}
				} else {
					PositionVector currentPosition = new PositionVector(x, y);
					this.startPositions.add(currentPosition);
					// TODO fix this after car has position vector within constructor
					// this.cars.add(new Car());
					this.grid[y][x] = ' ';
				}
			}
		}
		System.out.println(this.toString());
	}

	public SpaceType getSpaceType(PositionVector pos) {
		return Config.SpaceType.valueOf(getCharFromMatrix(pos));
	}

	private char getCharFromMatrix(PositionVector pos) {
		if (pos.getX() > this.width || pos.getY() > this.height) {
			throw new IllegalArgumentException("Position out of boundary.");
		}
		return this.grid[pos.getY()][pos.getX()];
	}

	public int getCarCount() {
		return this.cars.size();
	}

	public char getCarId(int index) {
		if (index < 0 || index >= this.getCarCount()) {
			throw new IllegalArgumentException("Index does not exist.");
		}
		return this.cars.get(index).getId();
	}

	public PositionVector getCarPos(int index) {
		if (index < 0 || index >= this.getCarCount()) {
			throw new IllegalArgumentException("Index does not exist.");
		}
		Car car = this.cars.get(index);
		// TODO get car position when it's fixed
		return new PositionVector();
	}

	public PositionVector getCarVelocity(int index) {
		Car car = this.cars.get(index);
		if (car == null) {
			throw new IllegalArgumentException("Index does not exist.");
		}
		return new PositionVector();
	}

	public char getFinishLineSymbol() {
		return this.finishLineSymbol;
	}

	public ArrayList<PositionVector> getFinishLinePosition() {
		return this.finishLinePosition;
	}

	public ArrayList<PositionVector> getStartPositions() {
		return this.startPositions;
	}

	/***
	 * Checks for wall, track, start symbol and at least one different symbol for
	 * the vehicles.
	 * 
	 * @return true if all criteria are met.
	 */
	private boolean checkIfTrackContentIsValid() {
		// check if the grid has consistent width
		for (int y = 0; y < this.grid.length; y++) {
			if (this.grid[y].length != this.width) {
				return false;
			}
		}

		if (this.getStartPositions().size() <= 0) {
			return false;
		}

		if (this.finishLineSymbol == '\u0000') {
			return false;
		}

		if (this.toString().indexOf(Config.SpaceType.WALL.getValue()) < 0) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		String gridString = "";
		char[][] gridCopy = this.grid.clone();

		for (Car car : this.cars) {
			// get position object from car and set values to the grid
		}
		for (int y = 0; y < this.height; y++) {
			for (int x = 0; x < this.width; x++) {
				gridString += gridCopy[y][x];
			}
			gridString += "\n";
		}
		return gridString;
	}

	public static void main(String[] args) {
		try {
			Track track = new Track(new File("tracks\\oval-clock-up.txt"));

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

}
