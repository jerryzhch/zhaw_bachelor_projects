package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.utils.FileIO;
import com.google.common.io.Files;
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
 * @author agboojer
 */
public class ConfigFileService {
    private static final Logger LOGGER = Logger.getLogger(ConfigFileService.class.getName());
    private static final Gson gson = FxGson.create();
    private static final String APPENDIX = "_ChessUltimate_GameConfig.json";
    private static boolean initialized;
    private static File CONFIG_DIRECTORY;
    private static Map<String, GameConfig> gameConfigs;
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
    public static void defaultInitialize() throws ServiceNotInitializedException {
        customInitialize(new File("config_files/"));
    }

    /**
     * @param rootDir: Directory where all files are to be stored/located
     */
    public static void customInitialize(File rootDir) throws ServiceNotInitializedException {
        fileIO = new FileIO();
        CONFIG_DIRECTORY = rootDir;

        if (!checkIfRootFolderExists())
            if (CONFIG_DIRECTORY.mkdir())
                LOGGER.log(Level.INFO, "CONFIG_FOLDER created\n");
            else
                LOGGER.log(Level.INFO, "CONFIG_FOLDER could not be created\n");

        gameConfigs = getGameConfigsFromFiles();

        LOGGER.log(Level.INFO, "GamconfigsMap initialized\n");

        LOGGER.log(Level.INFO, "ConfigFileService ready!\n");
        initialized = true;
    }

    /**
     * @return gameConfigs: Map of all stored gameConfigs
     * @throws ServiceNotInitializedException : customInitialize() (or defaultInitialize()) was not called
     */
    public static Map<String, GameConfig> getGameConfigs() throws ServiceNotInitializedException {
        checkIfInitialized();
        return gameConfigs;
    }

    /**
     * @param gameConfigName: Name of GameConfig
     * @return GameConfigModel object (if it exists)
     * @throws ServiceNotInitializedException : customInitialize() (or defaultInitialize()) was not called
     */
    public static GameConfig getGameConfig(String gameConfigName) throws ServiceNotInitializedException, GameConfigNotFoundException {
        checkIfInitialized();
        GameConfig g = gameConfigs.get(gameConfigName);
        if (g == null) {
            LOGGER.log(Level.WARNING, "Config requested with key " + gameConfigName + " does not exist\n");
            throw new GameConfigNotFoundException("GameConfigModel with key: " + gameConfigName + " does not exist");
        }
        return g;
    }

    /**
     * @param gameConfigName: Name of GameConfig
     * @param gameConfig:     GameConfig Object
     * @return true, if the operation succeeded
     * @throws ServiceNotInitializedException : customInitialize() (or defaultInitialize()) was not called
     */
    public static boolean saveGameConfig(String gameConfigName, GameConfig gameConfig) throws ServiceNotInitializedException, IOException {
        checkIfInitialized();
        boolean forceReload = saveToFileAsJson(gameConfigName, gameConfig);
        LOGGER.log(Level.INFO, "Config File saved to Configs folder successfully\n");

        if (forceReload) {
            gameConfigs.remove(gameConfigName);
            gameConfigs.put(gameConfigName, getGameConfigFromFile(new File(CONFIG_DIRECTORY + "/" + gameConfigName + APPENDIX)));

        } else {
            gameConfigs.put(gameConfigName, gameConfig);
            LOGGER.log(Level.INFO, "Config saved to gameConfig map successfully\n");
        }
        return true;
    }

    /**
     * @param gameConfigName: Name of GameConfig
     * @return true, if the operation succeeded
     * @throws ServiceNotInitializedException : customInitialize() (or defaultInitialize()) was not called
     */
    public static boolean deleteGameConfig(String gameConfigName) throws ServiceNotInitializedException {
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

    public static GameConfig getGameConfigFromFile(File file) throws IOException {
        if (Files.getFileExtension(file.getPath()).equals("json")) { // only consider json files
            return gson.fromJson(fileIO.readFile(file), GameConfig.class); // deserialize to java object (GameConfigModel)
        }
        return null;
    }

    /**
     * @throws ServiceNotInitializedException : customInitialize() (or defaultInitialize()) was not called
     */
    private static void checkIfInitialized() throws ServiceNotInitializedException {
        if (!initialized) {
            LOGGER.log(Level.SEVERE, "ConfigFileService was not initialized!\n");
            throw new ServiceNotInitializedException(ConfigFileService.class.getName() + " was not initialized\n " +
                    "Please run customInitialize()" + " or defaultInitialize()\n");
        }
    }

    private static Map<String, GameConfig> getGameConfigsFromFiles() throws ServiceNotInitializedException {
        List<File> filesFound = fileIO.getFilesInFolder(CONFIG_DIRECTORY); // get all files in folder
        if (filesFound.isEmpty()) {
            LOGGER.log(Level.WARNING, "No Files were found --> Creating empty GameConfig Map\n");
            return new HashMap<>();
        }

        Map<String, GameConfig> gc = new HashMap<>();
        for (File file : filesFound) {
            try {
                GameConfig g = getGameConfigFromFile(file);
                if (g != null) {
                    gc.put(g.getConfigName(), g);
                }
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Files to GameConfigModel Conversion failed!\n" + e.getMessage() + "\n");
                throw new ServiceNotInitializedException("Error during GameConfig files reading!");
            }
        }
        return gc;
    }

    /**
     * @return overriden config
     * @throws IOException IOException
     */
    private static boolean saveToFileAsJson(String gameConfigName, GameConfig gameConfig) throws IOException {
        File file = fileIO.getFile(CONFIG_DIRECTORY, gameConfigName + APPENDIX); // get/create file "xyz.json"
        String gameConfigAsJson = gson.toJson(gameConfig); // serialize object to json
        if (!file.isFile()) {
            fileIO.postStringIntoFile(file, gameConfigAsJson, false); // store json into new file.
            return false;
        } else {
            LOGGER.log(Level.WARNING, "File with name " + gameConfigName + APPENDIX + " exists. Overwriting...\n");
            fileIO.postStringIntoFile(file, gameConfigAsJson, true); // store json into existing file.
            LOGGER.log(Level.WARNING, "Overwrite of " + gameConfigName + APPENDIX + " successful\n");
            return true;
        }
    }

    private static boolean checkIfRootFolderExists() {
        return CONFIG_DIRECTORY.exists();
    }
}
