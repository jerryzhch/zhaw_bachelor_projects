package ch.zhaw.pm3.checkmates.network;

import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.network.res.GameModelDouble;
import ch.zhaw.pm3.checkmates.services.ConfigFileService;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ConfigFileServiceTest {
    private final Logger logger = Logger.getLogger(ConfigFileServiceTest.class.getCanonicalName());
    private final String gameMockName = "gameMockConfig";
    private final String testDBPath = "JsonDBTesting/";
    private final File testDBDirectory = new File(testDBPath);
    ConfigFileService configFileService = new ConfigFileService(testDBPath);
    ConfigFileService configFileServiceSpy;

    GameConfigModel gameConfigModel;
    GameConfigModel spyGameConfigModel;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.initMocks(this);
        try (MockedConstruction<ConfigFileService> mocked = mockConstruction(ConfigFileService.class)) {
            gameConfigModel = new GameModelDouble().getGameModelDouble();
            configFileServiceSpy = spy(configFileService);
            spyGameConfigModel = spy(gameConfigModel);
        }
        logger.log(Level.INFO, "JsonReadWriteApiTest setup successful");
    }

    @Test
    @Order(1)
    void testGetGameConfigsIsEmpty() {
        assertTrue(configFileServiceSpy.getGameConfigs().isEmpty());
        logger.log(Level.INFO, "testGetGameConfigsIsEmpty successful");
    }

    @Test
    @Order(2)
    void testSaveGameConfig() {
        boolean result = configFileServiceSpy.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(1)).getConfigName();
        logger.log(Level.INFO, "testPostGameConfig successful");
    }

    @Test
    @Order(3)
    void testSaveForExistingFile() {
        boolean result = configFileServiceSpy.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(2)).getConfigName();
        logger.log(Level.INFO, "testPostForExistingFile successful");
    }

    @Test
    @Order(4)
    void testGetGameConfigs() {
        Map<String, GameConfigModel> filesFound = configFileServiceSpy.getGameConfigs();
        assertTrue(filesFound.size() == 1);
        logger.log(Level.INFO, "testGetGameConfigs successful");
    }

    @Test
    @Order(5)
    void testGetGameConfig() {
        GameConfigModel gameConfig = configFileServiceSpy.getGameConfig(gameMockName);
        assertTrue(gameConfig.equals(spyGameConfigModel));
        logger.log(Level.INFO, "testGetGameConfigs successful");
    }

    @Test
    @Order(6)
    void testDelete() {
        int mapSizeBefore = configFileServiceSpy.getGameConfigs().size();
        boolean result = configFileServiceSpy.deleteGameConfig(gameMockName);
        assertTrue(result);
        int mapSizeAfter = configFileServiceSpy.getGameConfigs().size();
        assertEquals(1, mapSizeBefore - mapSizeAfter);
        logger.log(Level.INFO, "testDelete successful");
    }

    @AfterAll
    void tearDown() {
        testDBDirectory.delete();
        logger.log(Level.INFO, "JsonReadWriteApiTest tearDown successful");
    }

}