package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitialized;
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
    private static boolean initialized;
    private static final Gson gson = FxGson.create();
    private static final String APPENDIX = "_ChessUltimate_GameConfig.json";
    private static File CONFIG_DIRECTORY;
    private static Map<String, GameConfigModel> gameConfigs;
    private static FileIO fileIO;

    /**
     * Ensures static use only of this class
     */
    private ConfigFileService() {
    }

    /**
     * Use this as standard
     * Parameterless defaultInitialize method defines the default folder for storing json files called "config_files"
     * located in the root directory
     */
    public static void defaultInitialize() {
        customInitialize(new File("config_files/"));
    }

    public static void customInitialize(File rootDir) {
        fileIO = new FileIO();
        CONFIG_DIRECTORY = rootDir;

        if (!checkIfRootFolderExists()) CONFIG_DIRECTORY.mkdir();
        LOGGER.log(Level.INFO, "CONFIG_FOLDER created\n");

        gameConfigs = getGameConfigsFromFiles();
        LOGGER.log(Level.INFO, "GamconfigsMap initialized\n");

        LOGGER.log(Level.INFO, "ConfigFileService ready!\n");
        initialized = true;
    }

    public static Map<String, GameConfigModel> getGameConfigs() throws ServiceNotInitialized {
        checkIfInitialized();
        return gameConfigs;
    }

    public static GameConfigModel getGameConfig(String gameConfigName) throws ServiceNotInitialized {
        checkIfInitialized();
        return gameConfigs.get(gameConfigName);
    }

    public static boolean saveGameConfig(String gameConfigName, GameConfigModel gameConfig) throws ServiceNotInitialized {
        checkIfInitialized();
        saveToFileAsJson(gameConfigName, gameConfig);
        LOGGER.log(Level.INFO, "Config File saved to Configs folder successfully\n");
        gameConfigs.put(gameConfigName, gameConfig);
        LOGGER.log(Level.INFO, "Config saved to gameConfig map successfully\n");
        return true;
    }

    public static boolean deleteGameConfig(String gameConfigName) throws ServiceNotInitialized {
        checkIfInitialized();
        if (fileIO.deleteFileFromString(CONFIG_DIRECTORY, gameConfigName + APPENDIX)) {
            LOGGER.log(Level.INFO, "Config File deleted from Configs folder successfully\n");
            gameConfigs.remove(gameConfigName);
            LOGGER.log(Level.INFO, "Config deleted from gameConfig map successfully\n");
            return true;
        }
        LOGGER.log(Level.SEVERE, "Something went wrong during game config deletion!\n");
        return false;
    }

    private static void checkIfInitialized() throws ServiceNotInitialized {
        if (!initialized) {
            throw new ServiceNotInitialized(ConfigFileService.class.getName() + " was not initialized\n " +
                    "Please run customInitialize()" + " or defaultInitialize()\n");
        }
    }

    private static boolean checkIfRootFolderExists() {
        if (!CONFIG_DIRECTORY.exists()) {
            return false;
        }
        return true;
    }

    private static Map<String, GameConfigModel> getGameConfigsFromFiles() {
        List<File> filesFound = fileIO.getFilesInFolder(CONFIG_DIRECTORY);
        if (filesFound.isEmpty()) {
            LOGGER.log(Level.WARNING, "No Files were found --> Creating empty GameConfig Map\n");
            return new HashMap<>();
        }

        Map<String, GameConfigModel> gc = new HashMap<>();
        for (File file : filesFound) {
            try {
                GameConfigModel g = gson.fromJson(fileIO.readFile(file), GameConfigModel.class);
                gc.put(g.getConfigName(), g);
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Files to Gameconfig Conversion failed!\n" + e.getMessage() + "\n");
            }
        }
        return gc;
    }

    private static void saveToFileAsJson(String gameConfigName, GameConfigModel gameConfig) {
        try {
            File file = fileIO.getFile(CONFIG_DIRECTORY, gameConfigName + APPENDIX);
            String gameConfigAsJson = gson.toJson(gameConfig);
            if (!file.isFile()) {
                fileIO.postStringIntoFile(file, gameConfigAsJson, false);
            } else {
                LOGGER.log(Level.WARNING, "File with name " + gameConfigName + APPENDIX + " exists. Overwriting...\n");
                fileIO.postStringIntoFile(file, gameConfigAsJson, true);
                LOGGER.log(Level.WARNING, "Overwrite of " + gameConfigName + APPENDIX + " successful\n");
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to write file " + gameConfigName + APPENDIX + "\n" + e.getMessage() + "\n");
        }

    }
}
