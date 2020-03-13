package Racetrack.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to handle track reading and map generation.
 */
public class TrackFileUtility extends FileIO {
    
    /** 
     * Reads form given map-file and generates a 2d char array of the map.
     * @param trackFile
     * @return char[][]
     * @throws FileNotFoundException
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