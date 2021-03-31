package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitialized;
import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.utils.ConfigManipulation;

import java.io.File;
import java.util.Map;

/**
 * ConfigFileService provides an interface for saving and retrieving game configurations.
 *
 * @author Agboola, Jeremiah (agboojer)
 */
public class ConfigFileService {
    private static boolean initialized;
    private static ConfigManipulation configManipulation;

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
        configManipulation = new ConfigManipulation(rootDir);
        initialized = true;
    }

    public static Map<String, GameConfigModel> getGameConfigs() throws ServiceNotInitialized {
        checkIfInitialized();
        return configManipulation.getGameConfigs();
    }

    public static GameConfigModel getGameConfig(String gameConfigName) throws ServiceNotInitialized {
        checkIfInitialized();
        return configManipulation.getGameConfig(gameConfigName);
    }

    public static boolean saveGameConfig(String gameConfigName, GameConfigModel gameConfig) throws ServiceNotInitialized {
        checkIfInitialized();
        return configManipulation.saveGameConfig(gameConfigName, gameConfig);
    }

    public static boolean deleteGameConfig(String gameConfigName) throws ServiceNotInitialized {
        checkIfInitialized();
        return configManipulation.deleteGameConfig(gameConfigName);
    }

    private static void checkIfInitialized() throws ServiceNotInitialized {
        if (!initialized) {
            throw new ServiceNotInitialized(ConfigFileService.class.getName() + " was not initialized\n " +
                    "Please run customInitialize()" + " or defaultInitialize()");
        }
    }

}
