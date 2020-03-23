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

/**
 * The FileIO class is a generic method to read the content of a file
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class FileIO {

	private static final Logger LOGGER = Logger.getLogger(FileIO.class.getName());


    /**
     * Parses a file based on a provided path and returns a content String.
     *
     * @param filePath is a {@link String} instance that leads to a file
     * @return the content of the file
     * @throws FileNotFoundException if the file was not found in the path
     */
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


    /**
     * Parses a provided file and returns a content String.
     *
     * @param file is a {@link File} object instance
     * @return the content of the file
     * @throws FileNotFoundException if the file was not found in the path
     */
    static String getFileContents(File file) throws FileNotFoundException {
        StringBuilder contentBuilder = new StringBuilder();
        try {
            Scanner fileReader = new Scanner(file, "UTF-8");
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
