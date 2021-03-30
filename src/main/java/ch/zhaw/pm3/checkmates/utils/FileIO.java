package ch.zhaw.pm3.checkmates.utils;

import java.io.*;
import java.util.Arrays;
import java.util.List;

/**
 * FileIO provides an interface for file manipulations.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class FileIO {

    public List<File> getFilesInFolder(String path) {
        return Arrays.asList(new File(path).listFiles());
    }

    public File getFile(String path, String fileName) {
        return new File(new File(path), fileName);
    }

    public void postStringIntoFile(File file, String s, boolean overwriteFile) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, !overwriteFile));
        bufferedWriter.append(s);
        bufferedWriter.close();
    }

    public boolean deleteFileFromString(String path, String filename) {
        return new File(new File(path), filename).delete();
    }

    /**
     * Reads the content of a file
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
