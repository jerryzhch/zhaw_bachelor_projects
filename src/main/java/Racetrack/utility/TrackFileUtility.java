package Racetrack.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * The TrackFileUtility class handles the parses the track file and creates a map based on it
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class TrackFileUtility extends FileIO {

    /**
     * Reads from a given track file and generates a 2D char array map.
     *
     * @param trackFile is a {@link File} object instance
     * @return A 2D char array map (char[][])
     * @throws FileNotFoundException if the file was not found in the path
     */
    public static char[][] generateMap(File trackFile) throws FileNotFoundException{
        String trackFileContent = getFileContents(trackFile);
        List<String> mapList = new ArrayList<String>();
        for (String line : trackFileContent.split("\n")) {
            mapList.add(line);
        }
        char[][] grid = new char[mapList.size()][];
		for (int i = 0; i < mapList.size(); i++) {
			grid[i] = mapList.get(i).toCharArray();
        }
        return grid;
    }
}
