package Racetrack.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class FileIO {
	
	private static final Logger LOGGER = Logger.getLogger(FileIO.class.getName()); 

    static String getFileContents(String filePath) throws FileNotFoundException {

        StringBuilder contentBuilder = new StringBuilder();
        LOGGER.info("Trying to open and read file."); 
        try (Stream<String> stream = Files.lines(Paths.get(filePath), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s).append("\n"));
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Could not read file.", e);
        }
        return contentBuilder.toString();
    }

    static String getFileContents(File file) throws FileNotFoundException {
        StringBuilder contentBuilder = new StringBuilder();
        try {
            Scanner fileReader = new Scanner(file);
            LOGGER.info("Trying to read file."); 
            while (fileReader.hasNextLine()) {
                contentBuilder.append(fileReader.nextLine()).append("\n");
            }
            fileReader.close();
        } catch (FileNotFoundException e) {
            throw e;
        }
        return contentBuilder.toString();
    }
}