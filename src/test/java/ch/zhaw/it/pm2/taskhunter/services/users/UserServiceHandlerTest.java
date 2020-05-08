package ch.zhaw.it.pm2.taskhunter.services.users;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class UserServiceHandlerTest {

    @Mock
    ApiInterface api;
    @Mock
    FileIO fileIO;

    private final String exampleJson = "{id: 1}";
    private final String path = "user";
    private final String fileName = "1.json";
    private final File file = mock(File.class);
    private final File[] singleFileArray = {file};

    UserServiceHandler userServiceHandler;

    @BeforeEach
    void setUp() {
        api = new GenericApi(fileIO, "");
        userServiceHandler = new UserServiceHandler(api);
        configureApi();
        configureFileIO();
    }

    private void configureFileIO() {
        try {
            when(fileIO.getFilesInFolder(any())).thenReturn(singleFileArray);
            when(fileIO.getFile(path, fileName)).thenReturn(file);
            when(fileIO.getNextAvailableId(singleFileArray)).thenReturn(BigDecimal.ONE);
            when(fileIO.readFile(file)).thenReturn(exampleJson);
            doNothing().when(fileIO).writeFile(file, exampleJson);
            doNothing().when(fileIO).overwriteFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void configureApi() {
        Map<BigDecimal, String> ret = new HashMap<>();
        ret.put(BigDecimal.ONE, exampleJson);
        when(api.get()).thenReturn(ret);
        when(api.get(BigDecimal.ONE)).thenReturn(exampleJson);
        when(api.post(anyString())).thenReturn(true);
        when(api.put(BigDecimal.ONE, exampleJson)).thenReturn(true);
        when(api.delete(BigDecimal.ONE)).thenReturn(true);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, String> res = api.get();

        assertEquals(1, res.size());

        try {
            verify(fileIO).getFilesInFolder(path);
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
            verify(fileIO).getFile(path, fileName);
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
            verify(fileIO).getFilesInFolder(path);
            verify(fileIO).getNextAvailableId(singleFileArray);
            verify(fileIO).writeFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Test
    void testDelete() {
        boolean res = api.delete(BigDecimal.ONE);

        assertTrue(res);
        try {
            verify(fileIO).getFile(path, fileName);
            verify(file).delete();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Test
    void testPut() {
        boolean res = api.put(BigDecimal.ONE, exampleJson);

        assertTrue(res);

        try {
            verify(fileIO).getFile(path, fileName);
            verify(fileIO).overwriteFile(file, exampleJson);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}