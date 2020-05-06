package ch.zhaw.it.pm2.taskhunter.network;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import ch.zhaw.it.pm2.taskhunter.utility.JsonHelper;
import com.google.gson.JsonElement;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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

    public GenericApi(String apiUrl) {
        API_URL = apiUrl;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<Integer, JsonElement> get() {
        Map<Integer, JsonElement> users = new HashMap<>();
        try {
            File[] files = fileHandler.getFilesInFolder(API_URL);
            for (File file : files) {
                String id = file.getName().substring(0, file.getName().lastIndexOf("."));
                String jsonStringified = fileHandler.readFile(file);
                JsonElement jsonParsed = jsonHelper.parseJsonFromString(jsonStringified);
                users.put(Integer.parseInt(id), jsonParsed);
            }
        } catch (IOException e) {
            System.out.println("[ERROR] " + e);
        }

        return users;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public JsonElement get(Integer id) {
        JsonElement jsonParsed = null;
        try {
            File[] files = fileHandler.getFilesInFolder(API_URL);
            File file = fileHandler.getFile(API_URL, id + ".json");
            String jsonStringified = fileHandler.readFile(file);
            jsonParsed = jsonHelper.parseJsonFromString(jsonStringified);
        } catch (IOException e) {
            System.out.println("[ERROR] " + e);
        }

        return jsonParsed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public JsonElement post(String jsonStringified) {
        JsonElement jsonParsed = null;
        try {
            File[] files = fileHandler.getFilesInFolder(API_URL);
            Integer nextAvailableId = fileHandler.getNextAvailableId(files);
            File file = fileHandler.getFile(API_URL, nextAvailableId + ".json");
            fileHandler.writeFile(file, jsonStringified);
            jsonParsed = jsonHelper.parseJsonFromString(jsonStringified);
        } catch (IOException e) {
            System.out.println("[ERROR] " + e);
        }
        return jsonParsed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public JsonElement put(Integer id, String jsonStringified) {
        JsonElement jsonParsed = null;
        try {
            File file = fileHandler.getFile(API_URL, id + ".json");
            fileHandler.overwriteFile(file, jsonStringified);
            jsonParsed = jsonHelper.parseJsonFromString(jsonStringified);
        } catch (IOException e) {
            System.out.println("[ERROR] " + e);
        }
        return jsonParsed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(Integer id) {
        try {
            File file = fileHandler.getFile(API_URL, id + ".json");
            if (file.delete()) {
                System.out.println("File deleted successfully");
            } else {
                System.out.println("Failed to delete the file");
            }
        } catch (IOException e) {
            System.out.println("[ERROR] " + e);
        }
    }
}
