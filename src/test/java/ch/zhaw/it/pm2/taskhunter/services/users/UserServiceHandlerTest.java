package ch.zhaw.it.pm2.taskhunter.services.users;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import ch.zhaw.it.pm2.taskhunter.utility.JsonHelper;
import com.google.gson.JsonElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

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
    @Mock
    JsonHelper jsonHelper;

    private final String exampleTask = "{id: 1}";

    UserServiceHandler userServiceHandler;

    @BeforeEach
    void setUp() {
        api = new GenericApi(fileIO, jsonHelper, "");
        userServiceHandler = new UserServiceHandler(api);
        configureApi();
        configureFileIO();
    }

    private void configureFileIO() {
        //todo 
    }

    private void configureApi() {
        JsonElement jsonElement = mock(JsonElement.class);
        Map<BigDecimal, JsonElement> ret = new HashMap<>();
        ret.put(BigDecimal.ONE, jsonElement);
        when(api.get()).thenReturn(ret);
        when(api.get(BigDecimal.ONE)).thenReturn(exampleTask);
        when(api.post(anyString())).thenReturn(true);
        when(api.put(BigDecimal.ONE, exampleTask)).thenReturn(true);
        when(api.delete(BigDecimal.ONE)).thenReturn(true);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, JsonElement> res = api.get();

        assertEquals(1, res.size());

        verify(jsonHelper).parseJsonFromString(any());
        /*
        * FileIO.getFilesInFolder(API_URL);
        * FileIO.readFile(file);
        * */
    }

    @Test
    void testGet() {
        String res = api.get(BigDecimal.ONE);

        assertEquals(res, exampleTask);

        //todo change any to exampleJson after fileIO non-static change
        verify(jsonHelper).parseJsonFromString(any());

    }

    @Test
    void testPost() {
        boolean res = api.post(exampleTask);
        //todo check file io calls

    }

    @Test
    void testDelete() {
        boolean res = api.delete(BigDecimal.ONE);
        //check file io calls
    }

    @Test
    void testPut() {
        boolean res = api.put(BigDecimal.ONE, exampleTask);
        //check file io calls
    }
}