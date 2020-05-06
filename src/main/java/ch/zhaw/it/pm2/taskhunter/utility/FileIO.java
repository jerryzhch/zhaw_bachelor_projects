package ch.zhaw.it.pm2.taskhunter.utility;

import java.io.*;
import java.util.logging.Logger;

/**
 * The FileIO class is a generic method to read and write the content of a file
 *
 * @author Marc Egolf (egolfmar)
 */
public class FileIO {

    private static final Logger LOGGER = Logger.getLogger(FileIO.class.getName());

    public File getFile(String path, String fileName) throws FileNotFoundException {
        return new File(new File(path), fileName);
    }

    public InputStream getFileInputStream(File file) throws IOException {
        return new FileInputStream(file);
    }

    public String readFromInputStream(InputStream inputStream) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        }
        return stringBuilder.toString();
    }

    public void writeToFile(File file, String jsonStringified) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
        bufferedWriter.append(' ');
        bufferedWriter.append(jsonStringified);
        bufferedWriter.close();
    }

}
