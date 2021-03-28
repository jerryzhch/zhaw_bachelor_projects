package ch.zhaw.pm3.checkmates.network;

import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import ch.zhaw.pm3.checkmates.network.res.GameModelDouble;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class JsonReadWriteApiTest {
    private final Logger logger = Logger.getLogger(JsonReadWriteApiTest.class.getCanonicalName());
    private final String fileName = "gameMockConfig_ChessUltimate_GameConfig";
    private final String testDBPath = "JsonDBTesting/";
    private final File testDBDirectory = new File(testDBPath);
    JsonReadWriteApi api = new JsonReadWriteApi(testDBPath);
    JsonReadWriteApi apiSpy;

    GameConfigModel gameConfigModel;
    GameConfigModel spyGameConfigModel;

    @BeforeAll
    void setUp() {
        MockitoAnnotations.initMocks(this);
        try (MockedConstruction<JsonReadWriteApi> mocked = mockConstruction(JsonReadWriteApi.class)) {
            gameConfigModel = new GameModelDouble().getGameModelDouble();
            apiSpy = spy(api);
            spyGameConfigModel = spy(gameConfigModel);
            when(apiSpy.getDB_FOLDER_PATH()).thenReturn(testDBPath);
        }
        logger.log(Level.INFO, "JsonReadWriteApiTest setup successful");
    }

    @Test
    @Order(1)
    void testGetGameConfigsIsEmpty() {
        assertThrows(FileNotFoundException.class, () -> apiSpy.getGameConfigs());
        logger.log(Level.INFO, "testGetGameConfigsIsEmpty successful");
    }

    @Test
    @Order(2)
    void testPostGameConfig() {
        boolean result = apiSpy.postGameConfig(spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(3)).getPlayerNameCreatingConfig();
        logger.log(Level.INFO, "testPostGameConfig successful");
    }

    @Test
    @Order(3)
    void testPostForExistingFile() {
        boolean result = apiSpy.postGameConfig(spyGameConfigModel);
        assertTrue(result);
        verify(spyGameConfigModel, times(6)).getPlayerNameCreatingConfig();
        logger.log(Level.INFO, "testPostForExistingFile successful");
    }

    @Test
    @Order(4)
    void testGetGameConfigs() {
        try {
            List<GameConfigModel> filesFound = apiSpy.getGameConfigs();
            verify(apiSpy, times(2)).getAllFileNamesInDBFolder();
            assertTrue(filesFound.size() >= 1);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        logger.log(Level.INFO, "testGetGameConfigs successful");
    }

    @Test
    @Order(5)
    void testDelete() {
        List<String> fileNamesBefore = apiSpy.getAllFileNamesInDBFolder();
        boolean result = apiSpy.deleteGameConfig(fileName);
        assertTrue(result);
        List<String> fileNames = apiSpy.getAllFileNamesInDBFolder();
        assertEquals(1, fileNamesBefore.size() - fileNames.size());
        logger.log(Level.INFO, "testDelete successful");
    }

    @AfterAll
    void tearDown() {
        testDBDirectory.delete();
        logger.log(Level.INFO, "JsonReadWriteApiTest tearDown successful");
    }

}