package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.utils.res.GameModelDouble;
import org.junit.jupiter.api.*;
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
class ConfigManipulationTest {
    private final Logger logger = Logger.getLogger(ConfigManipulationTest.class.getCanonicalName());
    private final String gameMockName = "gameMockConfig";
    private final String testDBPath = "JsonDBTesting/";
    private final File testDBDirectory = new File(testDBPath);
    ConfigManipulation configManipulation = new ConfigManipulation(testDBDirectory);
    ConfigManipulation configManipulationSpy;

    GameConfigModel gameConfigModel;
    GameConfigModel spyGameConfigModel;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameConfigModel = new GameModelDouble().getGameModelDouble();
        configManipulationSpy = spy(configManipulation);
        spyGameConfigModel = spy(gameConfigModel);
        logger.log(Level.INFO, "JsonReadWriteApiTest setup successful");
    }

    @Test
    @Order(1)
    void testGetGameConfigsIsEmpty() {
        assertTrue(configManipulationSpy.getGameConfigs().isEmpty());
        logger.log(Level.INFO, "testGetGameConfigsIsEmpty successful");
    }

    @Test
    @Order(2)
    void testSaveGameConfig() {
        boolean result = configManipulationSpy.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(1)).getConfigName();
        logger.log(Level.INFO, "testPostGameConfig successful");
    }

    @Test
    @Order(3)
    void testSaveForExistingFile() {
        boolean result = configManipulationSpy.saveGameConfig(spyGameConfigModel.getConfigName(), spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(2)).getConfigName();
        logger.log(Level.INFO, "testPostForExistingFile successful");
    }

    @Test
    @Order(4)
    void testGetGameConfigs() {
        Map<String, GameConfigModel> filesFound = configManipulationSpy.getGameConfigs();
        assertEquals(filesFound.size(), 1);
        logger.log(Level.INFO, "testGetGameConfigs successful");
    }

    @Test
    @Order(5)
    void testGetGameConfig() {
        GameConfigModel gameConfig = configManipulationSpy.getGameConfig(gameMockName);
        assertEquals(spyGameConfigModel, gameConfig);
        logger.log(Level.INFO, "testGetGameConfigs successful");
    }

    @Test
    @Order(6)
    void testDelete() {
        int mapSizeBefore = configManipulationSpy.getGameConfigs().size();
        boolean result = configManipulationSpy.deleteGameConfig(gameMockName);
        assertTrue(result);
        int mapSizeAfter = configManipulationSpy.getGameConfigs().size();
        assertEquals(1, mapSizeBefore - mapSizeAfter);
        logger.log(Level.INFO, "testDelete successful");
    }

    @AfterAll
    void tearDown() {
        assertTrue(testDBDirectory.delete());
        logger.log(Level.INFO, "JsonReadWriteApiTest tearDown successful");
    }

}
