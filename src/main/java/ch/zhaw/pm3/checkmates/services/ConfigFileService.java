package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.utils.FileIO;
import com.google.gson.Gson;
import org.hildan.fxgson.FxGson;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * ConfigFileService provides an interface for saving and retrieving game configurations.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class ConfigFileService {
    private static final Logger LOGGER = Logger.getLogger(ConfigFileService.class.getName());
    private static final Gson gson = FxGson.create();
    private final String CONFIG_PATH;
    private final String APPENDIX = "_ChessUltimate_GameConfig.json";
    private final Map<String, GameConfigModel> gameConfigs;
    private final FileIO fileIO;

    /**
     * Use this as standard
     * Parameterless constructor defines default folder for storing json files called "config_files"
     * located in the root directory
     */
    public ConfigFileService() {
        this("config_files/");
    }

    public ConfigFileService(String customRootFolderPath) {
        this.fileIO = new FileIO();
        this.CONFIG_PATH = customRootFolderPath;

        if (!checkIfRootFolderExists()) new File(CONFIG_PATH).mkdir();
        LOGGER.log(Level.INFO, "CONFIG_FOLDER created");

        gameConfigs = getGameConfigsFromFiles();
        LOGGER.log(Level.INFO, "GamconfigsMap initialized");

        LOGGER.log(Level.INFO, "ConfigFileService ready!");
    }

    public Map<String, GameConfigModel> getGameConfigs() {
        return gameConfigs;
    }

    public GameConfigModel getGameConfig(String gameConfigName) {
        return gameConfigs.get(gameConfigName);
    }

    public boolean saveGameConfig(String gameConfigName, GameConfigModel gameConfig) {
        saveToFileAsJson(gameConfigName, gameConfig);
        LOGGER.log(Level.INFO, "Config File saved to Configs folder successfully");
        gameConfigs.put(gameConfigName, gameConfig);
        LOGGER.log(Level.INFO, "Config saved to gameConfig map successfully");
        return true;
    }

    public boolean deleteGameConfig(String gameConfigName) {
        if (fileIO.deleteFileFromString(CONFIG_PATH, gameConfigName + APPENDIX)) {
            LOGGER.log(Level.INFO, "Config File deleted from Configs folder successfully");
            gameConfigs.remove(gameConfigName);
            LOGGER.log(Level.INFO, "Config deleted from gameConfig map successfully");
            return true;
        }
        LOGGER.log(Level.SEVERE, "Something went wrong during game config deletion!");
        return false;
    }

    private void saveToFileAsJson(String gameConfigName, GameConfigModel gameConfig) {
        try {
            File file = fileIO.getFile(CONFIG_PATH, gameConfigName + APPENDIX);
            String gameConfigAsJson = gson.toJson(gameConfig);
            if (!file.isFile()) {
                fileIO.postStringIntoFile(file, gameConfigAsJson, false);
            } else {
                LOGGER.log(Level.WARNING, "File with name " + gameConfigName + APPENDIX + " exists. Overwriting...");
                fileIO.postStringIntoFile(file, gameConfigAsJson, true);
                LOGGER.log(Level.WARNING, "Overwrite of " + gameConfigName + APPENDIX + " successful");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to write file " + gameConfigName + APPENDIX + "\n" + e.getMessage());
        }

    }

    private Map<String, GameConfigModel> getGameConfigsFromFiles() {
        List<File> filesFound = fileIO.getFilesInFolder(CONFIG_PATH);
        if (filesFound.isEmpty()) {
            LOGGER.log(Level.WARNING, "No Files were found --> Creating empty GameConfig Map");
            return new HashMap<>();
        }

        Map<String, GameConfigModel> gc = new HashMap<>();
        for (File file : filesFound) {
            try {
                GameConfigModel g = gson.fromJson(fileIO.readFile(file), GameConfigModel.class);
                gc.put(g.getConfigName(), g);
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Files to Gameconfig Conversion failed!\n" + e.getMessage());
            }
        }
        return gc;
    }

    private boolean checkIfRootFolderExists() {
        if (!new File(CONFIG_PATH).exists()) {
            return false;
        }
        return true;
    }

}
