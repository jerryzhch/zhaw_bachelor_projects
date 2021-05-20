package ch.zhaw.pm3.checkmates.utils;

import java.io.*;
import java.util.Arrays;
import java.util.List;

/**
 * FileIO provides an interface for file manipulations.
 *
 * @author agboojer
 */
public class FileIO {
    /**
     * gets all files in the given directory
     *
     * @param rootDir the given directory
     * @return List of File
     */
    public List<File> getFilesInFolder(File rootDir) {
        return Arrays.asList(rootDir.listFiles());
    }

    /**
     * gets the specified file from a dir and a filename
     *
     * @param rootDir  the given directory
     * @param fileName the given filename
     * @return File
     */
    public File getFile(File rootDir, String fileName) {
        return new File(rootDir, fileName);
    }

    /**
     * saves the specified file into the directory
     *
     * @param file          the given file to save
     * @param s             the given content to save
     * @param overwriteFile the flag which indicates whether an existing file should be overwritten
     * @throws IOException IOException
     */
    public void postStringIntoFile(File file, String s, boolean overwriteFile) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, !overwriteFile));
        bufferedWriter.append(s);
        bufferedWriter.close();
    }

    /**
     * deletes the specified file in a given directory
     *
     * @param rootDir  the given directory
     * @param filename the specified file for deleten
     * @return true if file was sucessfully deleted
     */
    public boolean deleteFileFromString(File rootDir, String filename) {
        return new File(rootDir, filename).delete();
    }

    /**
     * reads from a given File
     *
     * @param file the given File
     * @return string the file content
     * @throws IOException IOException
     */
    public String readFile(File file) throws IOException {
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
}
