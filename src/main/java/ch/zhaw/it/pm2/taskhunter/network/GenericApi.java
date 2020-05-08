package ch.zhaw.it.pm2.taskhunter.network;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import ch.zhaw.it.pm2.taskhunter.utility.JsonHelper;
import com.google.gson.JsonElement;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The UserApi class handles all request of the concerning the user
 *
 * @author Marc Egolf (egolfmar)
 */
public class GenericApi implements ApiInterface {

    //TODO: Does static fileHandler and JsonHelper for all API instances make sense?
    private static final FileIO fileHandler = new FileIO();
    private static final JsonHelper jsonHelper = new JsonHelper();
    private final String API_URL;
    private static final Logger LOGGER = Logger.getLogger(ApiInterface.class.getName());

    public GenericApi(FileIO fileIO, JsonHelper jsonHelper, String apiUrl) {
        API_URL = apiUrl;
        File f = new File(API_URL);
        if (!(f.exists() && f.isDirectory())) {
            f.mkdir();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, JsonElement> get() {
        Map<BigDecimal, JsonElement> users = new HashMap<>();
        try {
            File[] files = FileIO.getFilesInFolder(API_URL);
            for (File file : files) {
                String id = file.getName().substring(0, file.getName().lastIndexOf("."));
                String jsonStringified = FileIO.readFile(file);
                JsonElement jsonParsed = jsonHelper.parseJsonFromString(jsonStringified);
                users.put(new BigDecimal(id), jsonParsed);
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE,  e.getMessage());
        }

        return users;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String get(BigDecimal id) {
        String jsonStringified = null;
        try {
            File file = FileIO.getFile(API_URL, id + ".json");
            jsonStringified = FileIO.readFile(file);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE,  e.getMessage());
        }

        return jsonStringified;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean post(String jsonStringified) {
        try {
            File[] files = FileIO.getFilesInFolder(API_URL);
            BigDecimal nextAvailableId = FileIO.getNextAvailableId(files);
            File file = FileIO.getFile(API_URL, nextAvailableId + ".json");
            FileIO.writeFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE,  e.getMessage());
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean put(BigDecimal id, String jsonStringified) {
        try {
            File file = FileIO.getFile(API_URL, id + ".json");
            FileIO.overwriteFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE,  e.getMessage());
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(BigDecimal id) {
        try {
            File file = FileIO.getFile(API_URL, id + ".json");
            if (file.delete()) {
                LOGGER.log(Level.INFO, "File deleted successfully");
                return true;
            } else {
                LOGGER.log(Level.SEVERE, "Failed to delete file.");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }
        return false;
    }
}
