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

    UserServiceHandler userServiceHandler;

    @BeforeEach
    void setUp() {
        api = new GenericApi(fileIO, jsonHelper, "");
        userServiceHandler = new UserServiceHandler(api);
        configureApi();
    }

    private void configureApi() {
        JsonElement jsonElement = mock(JsonElement.class);
        Map<BigDecimal, JsonElement> ret = new HashMap<>();
        ret.put(BigDecimal.ONE, jsonElement);
        when(api.get()).thenReturn(ret);
        when(api.get(BigDecimal.ONE)).thenReturn("");
        when(api.post(anyString())).thenReturn(true);
        when(api.put(BigDecimal.ONE, "")).thenReturn(true);
        when(api.delete(BigDecimal.ONE)).thenReturn(true);
    }

    @Test
    void get() {
        api.get();
        verify(jsonHelper).parseJsonFromString(any());
    }

    @Test
    void testGet() {
    }

    @Test
    void post() {
    }

    @Test
    void delete() {
    }

    @Test
    void put() {
    }
}