package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.GameConfigNotFound;
import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitialized;
import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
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
    private GameConfigModel spyGameConfigModel;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.openMocks(this);
        GameConfigModel gameConfigModel = new GameModelDouble().getGameModelDouble();
        try (MockedStatic<ConfigFileService> configFileServiceMock = mockStatic(ConfigFileService.class)) {
            configFileServiceMock.when(() -> ConfigFileService.customInitialize(any(File.class))).thenCallRealMethod();
            configFileServiceMock.when(ConfigFileService::getGameConfigs).thenCallRealMethod();
            configFileServiceMock.when(() -> ConfigFileService.saveGameConfig(anyString(), any(GameConfigModel.class))).thenCallRealMethod();
            configFileServiceMock.when(() -> ConfigFileService.deleteGameConfig(anyString())).thenCallRealMethod();

        }
        spyGameConfigModel = spy(gameConfigModel);
        LOGGER.log(Level.INFO, "JsonReadWriteApiTest setup successful\n");
    }

    @Test
    @Order(1)
    void testNotInitialized() {
        assertThrows(ServiceNotInitialized.class, () -> ConfigFileService.deleteGameConfig(gameMockName));
        assertThrows(ServiceNotInitialized.class, () -> ConfigFileService.getGameConfig(gameMockName));
        assertThrows(ServiceNotInitialized.class, ConfigFileService::getGameConfigs);
        assertThrows(ServiceNotInitialized.class, () -> ConfigFileService.saveGameConfig(gameMockName, spyGameConfigModel));
        // Correctly initialize ConfigFileService
        try {
            ConfigFileService.customInitialize(testDBDirectory);
        } catch (ServiceNotInitialized serviceNotInitialized) {
            LOGGER.log(Level.SEVERE, "Error during GameConfig files reading! Aborting initializing process\n" + serviceNotInitialized.getMessage() + "\n");
        }
        LOGGER.log(Level.INFO, "testNotInitialized successful\n");
    }

    @Test
    @Order(2)
    void testGetGameConfigsIsEmpty() {
        try {
            assertTrue(ConfigFileService.getGameConfigs().isEmpty());
            assertThrows(GameConfigNotFound.class, () -> ConfigFileService.getGameConfig(gameMockName));
        } catch (ServiceNotInitialized serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        LOGGER.log(Level.INFO, "testGetGameConfigsIsEmpty successful\n");
    }

    @Test
    @Order(3)
    void testSaveGameConfig() {
        boolean result = false;
        try {
            result = ConfigFileService.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        } catch (ServiceNotInitialized | IOException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertTrue(result);
        verify(spyGameConfigModel, times(1)).getConfigName();
        LOGGER.log(Level.INFO, "testPostGameConfig successful\n");
    }

    @Test
    @Order(4)
    void testSaveForExistingFile() {
        boolean result = false;
        try {
            result = ConfigFileService.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        } catch (ServiceNotInitialized | IOException serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertTrue(result);
        verify(spyGameConfigModel, times(2)).getConfigName();
        LOGGER.log(Level.INFO, "testPostForExistingFile successful\n");
    }

    @Test
    @Order(5)
    void testGetGameConfigs() {
        Map<String, GameConfigModel> filesFound = null;
        try {
            filesFound = ConfigFileService.getGameConfigs();
        } catch (ServiceNotInitialized serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assert filesFound != null;
        assertEquals(filesFound.size(), 1);
        LOGGER.log(Level.INFO, "testGetGameConfigs successful\n");
    }

    @Test
    @Order(6)
    void testGetGameConfig() {
        GameConfigModel gameConfig = null;
        try {
            gameConfig = ConfigFileService.getGameConfig(gameMockName);
        } catch (ServiceNotInitialized | GameConfigNotFound serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
        assertEquals(spyGameConfigModel, gameConfig);
        LOGGER.log(Level.INFO, "testGetGameConfigs successful\n");
    }

    @Test
    @Order(7)
    void testDelete() {
        try {
            int mapSizeBefore = ConfigFileService.getGameConfigs().size();
            boolean result = ConfigFileService.deleteGameConfig(gameMockName);
            assertTrue(result);
            int mapSizeAfter = ConfigFileService.getGameConfigs().size();
            assertEquals(1, mapSizeBefore - mapSizeAfter);
            LOGGER.log(Level.INFO, "testDelete successful\n");
        } catch (ServiceNotInitialized serviceNotInitialized) {
            LOGGER.log(Level.INFO, "ConfigFileService was not initialized properly\n" + serviceNotInitialized.getMessage() + "\n");
        }
    }

    @AfterAll
    void tearDown() {
        assertTrue(testDBDirectory.delete());
        LOGGER.log(Level.INFO, "JsonReadWriteApiTest tearDown successful\n");
    }

}
