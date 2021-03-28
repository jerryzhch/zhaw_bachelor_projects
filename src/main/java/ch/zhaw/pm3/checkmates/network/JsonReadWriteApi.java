package ch.zhaw.pm3.checkmates.network;

import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.io.*;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * JsonReadWriteApi provides an interface for reading, writing and storing json files.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class JsonReadWriteApi {
    private static final Logger LOGGER = Logger.getLogger(JsonReadWriteApi.class.getName());
    private final String DB_FOLDER_PATH;
    private final String APPENDIX = "_ChessUltimate_GameConfig.json";
    private final Gson gson;
    ObjectMapper mapper;

    /**
     * Use this as standard
     * Parameterless constructor defines default folder for storing json files called "jsonDB"
     * located in the root directory
     */
    public JsonReadWriteApi() {
        this("jsonDB/");
    }

    public JsonReadWriteApi(String customRootFolderPath) {
        DB_FOLDER_PATH = customRootFolderPath;
        checkIfRootFolderExists();
        this.gson = FxGson.create();
        mapper = new ObjectMapper();
        LOGGER.log(Level.INFO, "JsonReadWriteApi initialized");
    }

    public List<GameConfigModel> getGameConfigs() throws FileNotFoundException {
        List<String> filesFound = getAllFileNamesInDBFolder();
        if (filesFound.isEmpty()) {
            LOGGER.log(Level.WARNING, "No Files were found");
            throw new FileNotFoundException();
        }
        List<GameConfigModel> gameConfigs = new ArrayList<>();
        for (String fileName : filesFound) {
            try {
                gameConfigs.add(gson.fromJson(readFile(getFile(DB_FOLDER_PATH, fileName)), GameConfigModel.class));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return gameConfigs;
    }

    public boolean postGameConfig(GameConfigModel gameConfig) {
        try {
            File file = getFile(getDB_FOLDER_PATH(), gameConfig.getPlayerNameCreatingConfig() + APPENDIX);
            if (!new File(getDB_FOLDER_PATH() + file.getPath()).isFile()) {
                mapper.writeValue(Paths.get(getDB_FOLDER_PATH() + gameConfig.getPlayerNameCreatingConfig() + APPENDIX).toFile(), gameConfig);
            } else {
                LOGGER.log(Level.WARNING, "File with name " + gameConfig.getPlayerNameCreatingConfig() + APPENDIX + " exists. Overwriting...");
                mapper.writeValue(Paths.get(getDB_FOLDER_PATH() + gameConfig.getPlayerNameCreatingConfig() + APPENDIX).toFile(), gameConfig);
                LOGGER.log(Level.WARNING, "Overwrite of " + gameConfig.getPlayerNameCreatingConfig() + APPENDIX + " successful");
            }
            return true;

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to write file " + gameConfig.getPlayerNameCreatingConfig() + APPENDIX);
            return false;
        }
    }

    public boolean deleteGameConfig(String filename) {
        File file = getFile(getDB_FOLDER_PATH(), filename + ".json");
        if (file.delete()) {
            LOGGER.log(Level.INFO, "File deleted successfully");
            return true;
        }
        LOGGER.log(Level.SEVERE, "Failed to delete file.");
        return false;
    }

    public List<String> getAllFileNamesInDBFolder() {
        List<String> filenames = new ArrayList<>();
        for (File f : getAllGameConfigsFiles()) {
            filenames.add(f.getName());
        }
        return filenames;
    }

    public String getDB_FOLDER_PATH() {
        return DB_FOLDER_PATH;
    }

    private String readFile(File file) throws IOException {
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

    private File getFile(String path, String fileName) {
        return new File(new File(path), fileName);
    }

    private File[] getAllGameConfigsFiles() {
        return new File(getDB_FOLDER_PATH()).listFiles();
    }

    private void checkIfRootFolderExists() {
        File f = new File(getDB_FOLDER_PATH());
        if (!f.exists()) {
            f.mkdir();
        }
    }

}
