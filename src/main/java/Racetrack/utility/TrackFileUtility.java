package Racetrack.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class TrackFileUtility extends FileIO {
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