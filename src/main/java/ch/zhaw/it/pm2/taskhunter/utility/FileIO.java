package ch.zhaw.it.pm2.taskhunter.utility;

import java.io.*;
import java.math.BigDecimal;

/**
 * The FileIO class is a generic method to read and write the content of a file
 *
 * @author Marc Egolf (egolfmar)
 */
public class FileIO {

    /**
     * Gets all files which are stored in a specific folder
     *
     * @param path is the path of a specific folder
     * @throws FileNotFoundException if the provided path does not exist
     */
    public static File[] getFilesInFolder(String path) throws FileNotFoundException {
        return new File(path).listFiles();
    }

    /**
     * Gets a specific file from a specific folder
     *
     * @param path is the path of a specific folder
     * @param fileName is the name of a file that is stored in the provided path
     * @throws FileNotFoundException if the provided file does not exist
     */
    public static File getFile(String path, String fileName) throws FileNotFoundException {
        return new File(new File(path), fileName);
    }

    /**
     * Gets the next available id on the file(names) that already exist
     *
     * @param files is an array of file instances
     */
    public static BigDecimal getNextAvailableId(File[] files) {
        BigDecimal lastId = BigDecimal.ZERO;
        for (File file: files) {
            if (!file.getName().equals(".gitkeep")) {
                String fileNameWithExtension = file.getName();
                String fileNameWithoutExtension = fileNameWithExtension.substring(0, fileNameWithExtension.lastIndexOf("."));
                lastId = new BigDecimal(fileNameWithoutExtension);
            }
        }

        return lastId.add(BigDecimal.ONE);
    }

    /**
     * Reads the content of a file
     *
     * @param file is a {@link File} instance
     * @throws IOException if it is not possible to read the content of the file
     */
    public static String readFile(File file) throws IOException {
        InputStream inputStream = new FileInputStream(file);
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        }
        return stringBuilder.toString();
    }

    /**
     * Writes into a file
     *
     * @param file is a {@link File} instance
     * @param jsonStringified is a stringified json object
     * @throws IOException if it is not possible to write into the file
     */
    public static void writeFile(File file, String jsonStringified) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
        bufferedWriter.append(jsonStringified);
        bufferedWriter.close();
    }

    /**
     * Overwrites the current content of a file
     *
     * @param file is a {@link File} instance
     * @param jsonStringified is a stringified json object
     * @throws IOException if it is not possible to overwrite the content of the file
     */
    public static void overwriteFile(File file, String jsonStringified) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
        bufferedWriter.append(jsonStringified);
        bufferedWriter.close();
    }
}
