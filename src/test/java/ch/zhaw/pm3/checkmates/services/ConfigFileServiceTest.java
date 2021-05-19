package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFoundException;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitializedException;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.services.res.GameModelDouble;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ConfigFileServiceTest {
    private final Logger LOGGER = Logger.getLogger(ConfigFileServiceTest.class.getCanonicalName());
    private final String gameMockName = "gameMockConfig";
    private final String testDBPath = "JsonDBTesting/";
    private final File testDBDirectory = new File(testDBPath);
    private GameConfig spyGameConfig;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.openMocks(this);
        GameConfig gameConfig = GameModelDouble.getGameModelDouble();
        try (MockedStatic<ConfigFileService> configFileServiceMock = mockStatic(ConfigFileService.class)) {
            configFileServiceMock.when(() -> ConfigFileService.customInitialize(any(File.class))).thenCallRealMethod();
            configFileServiceMock.when(ConfigFileService::getGameConfigs).thenCallRealMethod();
            configFileServiceMock.when(() -> ConfigFileService.saveGameConfig(anyString(), any(GameConfig.class))).thenCallRealMethod();
            configFileServiceMock.when(() -> ConfigFileService.deleteGameConfig(anyString())).thenCallRealMethod();

        }
        spyGameConfig = spy(gameConfig);
        LOGGER.log(Level.INFO, "JsonReadWriteApiTest setup successful\n");
    }

    @Test
    @Order(1)
    void testNotInitialized() {
        assertThrows(ServiceNotInitializedException.class, () -> ConfigFileService.deleteGameConfig(gameMockName));
        assertThrows(ServiceNotInitializedException.class, () -> ConfigFileService.getGameConfig(gameMockName));
        assertThrows(ServiceNotInitializedException.class, ConfigFileService::getGameConfigs);
        assertThrows(ServiceNotInitializedException.class, () -> ConfigFileService.saveGameConfig(gameMockName, spyGameConfig));
        // Correctly initialize ConfigFileService
        try {
            ConfigFileService.customInitialize(testDBDirectory);
        } catch (ServiceNotInitializedException serviceNotInitialized) {
            LOGGER.log(Level.SEVERE, "Error during GameConfig files reading! Aborting initializing process\n" + serviceNotInitialized.getMessage() + "\n");
        }
        LOGGER.log(Level.INFO, "testNotInitialized successful\n");
    }

    @Test
    @Order(2)
    void testGetGameConfigsIsEmpty() {
        try {
            assertTrue(ConfigFileService.getGameConfigs().isEmpty());
            assertThrows(GameConfigNotFoundException.class, () -> ConfigFileService.getGameConfig(gameMockName));
        } catch (ServiceNotInitializedException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        LOGGER.log(Level.INFO, "testGetGameConfigsIsEmpty successful\n");
    }

    @Test
    @Order(3)
    void testSaveGameConfig() {
        boolean result = false;
        try {
            result = ConfigFileService.saveGameConfig(spyGameConfig.getConfigName(), spyGameConfig);
        } catch (ServiceNotInitializedException | IOException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertTrue(result);
        verify(spyGameConfig, times(1)).getConfigName();
        LOGGER.log(Level.INFO, "testPostGameConfig successful\n");
    }

    @Test
    @Order(4)
    void testSaveForExistingFile() {
        boolean result = false;
        try {
            result = ConfigFileService.saveGameConfig(spyGameConfig.getConfigName(), spyGameConfig);
        } catch (ServiceNotInitializedException | IOException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertTrue(result);
        verify(spyGameConfig, times(2)).getConfigName();
        LOGGER.log(Level.INFO, "testPostForExistingFile successful\n");
    }

    @Test
    @Order(5)
    void testGetGameConfigs() {
        Map<String, GameConfig> filesFound = null;
        try {
            filesFound = ConfigFileService.getGameConfigs();
        } catch (ServiceNotInitializedException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assert filesFound != null;
        assertEquals(filesFound.size(), 1);
        LOGGER.log(Level.INFO, "testGetGameConfigs successful\n");
    }

    @Test
    @Order(6)
    void testGetGameConfig() {
        GameConfig gameConfig = null;
        try {
            gameConfig = ConfigFileService.getGameConfig(gameMockName);
        } catch (ServiceNotInitializedException | GameConfigNotFoundException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertNotEquals(spyGameConfig, gameConfig);
        LOGGER.log(Level.INFO, "testGetGameConfigs successful\n");
    }

    @Test
    @Order(7)
    void testDelete() {
        // check if saving to map is working
        try {
            ConfigFileService.customInitialize(testDBDirectory);
        } catch (ServiceNotInitializedException e) {
            e.printStackTrace();
        }
        try {
            int mapSizeBefore = ConfigFileService.getGameConfigs().size();
            boolean result = ConfigFileService.deleteGameConfig(gameMockName);
            assertTrue(result);
            int mapSizeAfter = ConfigFileService.getGameConfigs().size();
            assertEquals(1, mapSizeBefore - mapSizeAfter);
            LOGGER.log(Level.INFO, "testDelete successful\n");
        } catch (ServiceNotInitializedException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
    }

    @AfterAll
    void tearDown() {
        assertTrue(testDBDirectory.delete());
        LOGGER.log(Level.INFO, "JsonReadWriteApiTest tearDown successful\n");
    }

}
