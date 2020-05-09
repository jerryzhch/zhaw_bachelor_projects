package ch.zhaw.it.pm2.taskhunter.network;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;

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

    private static final Logger LOGGER = Logger.getLogger(ApiInterface.class.getName());
    private final FileIO fileIo;
    private final String API_URL;
    private final String rootPath = "res/";

    public GenericApi(FileIO fileIo, String apiUrl) {
        this.fileIo = fileIo;
        API_URL = apiUrl;
        checkIfRootFolderExists(rootPath);
        checkIfSubFolderExists(API_URL);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<BigDecimal, String> get() {
        Map<BigDecimal, String> map = new HashMap<>();
        try {
            File[] files = fileIo.getFilesInFolder(API_URL);
            for (File file : files) {
                String id = file.getName().substring(0, file.getName().lastIndexOf("."));
                String jsonStringified = fileIo.readFile(file);
                map.put(new BigDecimal(id), jsonStringified);
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }

        return map;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, String> getOrgKeys() {
        Map<String, String> map = new HashMap<>();
        try {
            File[] files = fileIo.getFilesInFolder(API_URL);
            for (File file : files) {
                String orgKey = file.getName().substring(0, file.getName().lastIndexOf("."));
                String jsonStringified = fileIo.readFile(file);
                map.put(orgKey, jsonStringified);
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }

        return map;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String get(BigDecimal id) {
        String jsonStringified = null;
        try {
            File file = fileIo.getFile(API_URL, id + ".json");
            jsonStringified = fileIo.readFile(file);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }

        return jsonStringified;
    }

    /**
     * {@inheritDoc}
     */
    public String get(String orgKey) {
        String jsonStringified = null;
        try {
            File file = fileIo.getFile(API_URL, orgKey + ".json");
            jsonStringified = fileIo.readFile(file);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
        }

        return jsonStringified;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean post(String jsonStringified) {
        try {
            File[] files = fileIo.getFilesInFolder(API_URL);
            BigDecimal nextAvailableId = fileIo.getNextAvailableId(files);
            File file = fileIo.getFile(API_URL, nextAvailableId + ".json");
            fileIo.writeFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean post(String orgKey, String jsonStringified) {
        try {
            File[] files = fileIo.getFilesInFolder(API_URL);
            File file = fileIo.getFile(API_URL, orgKey + ".json");
            fileIo.writeFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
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
            File file = fileIo.getFile(API_URL, id + ".json");
            fileIo.overwriteFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
            return false;
        }
        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean put(String orgKey, String jsonStringified) {
        try {
            File file = fileIo.getFile(API_URL, orgKey + ".json");
            fileIo.overwriteFile(file, jsonStringified);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, e.getMessage());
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
            File file = fileIo.getFile(API_URL, id + ".json");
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

    private void checkIfSubFolderExists(String api_url) {
        File f = new File(api_url);
        if (!(f.exists() && f.isDirectory())) {
            f.mkdir();
        }
    }

    private void checkIfRootFolderExists(String rootPath) {
        File f = new File(rootPath);
        if (!f.exists()) {
            f.mkdir();
        }
    }
}
