package ch.zhaw.it.pm2.taskhunter.network;

import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GenericApiTest {

    private GenericApi api;
    private final String exampleJson = "{id: 1}";
    private final String apiUrl = "res/";
    private final String fileName = "1.json";
    private final File file = mock(File.class);
    private final File[] singleFileArray = {file};

    @Mock
    FileIO fileIO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        api = new GenericApi(fileIO,apiUrl);
        configureFileIO();
        configureFile();
    }

    private void configureFile() {
        when(file.getName()).thenReturn("1.json");
        when(file.delete()).thenReturn(true);
    }

    private void configureFileIO() {
        try {
            when(fileIO.getFilesInFolder(apiUrl)).thenReturn(singleFileArray);
            when(fileIO.getFile(apiUrl, fileName)).thenReturn(file);
            when(fileIO.getNextAvailableId(singleFileArray)).thenReturn(BigDecimal.ONE);
            when(fileIO.readFile(file)).thenReturn(exampleJson);
            doNothing().when(fileIO).writeFile(file, exampleJson);
            doNothing().when(fileIO).overwriteFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, String> res = api.get();

        assertEquals(1, res.size());

        try {
            verify(fileIO).getFilesInFolder(apiUrl);
            verify(file, times(2)).getName();
            verify(fileIO).readFile(any());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testGet() {
        String res = api.get(BigDecimal.ONE);

        assertEquals(res, exampleJson);
        try {
            verify(fileIO).getFile(apiUrl, fileName);
            verify(fileIO).readFile(any());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testPost() {
        boolean res = api.post(exampleJson);

        assertTrue(res);
        try {
            verify(fileIO).getFilesInFolder(apiUrl);
            verify(fileIO).getNextAvailableId(singleFileArray);
            verify(fileIO).writeFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testPut() {
        boolean res = api.put(BigDecimal.ONE, exampleJson);

        assertTrue(res);

        try {
            verify(fileIO).getFile(apiUrl, fileName);
            verify(fileIO).overwriteFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testDelete() {
        boolean res = api.delete(BigDecimal.ONE);

        assertTrue(res);
        try {
            verify(fileIO).getFile(apiUrl, fileName);
            verify(file).delete();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}