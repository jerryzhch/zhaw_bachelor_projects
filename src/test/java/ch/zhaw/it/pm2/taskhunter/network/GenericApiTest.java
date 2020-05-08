package ch.zhaw.it.pm2.taskhunter.network;

import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import ch.zhaw.it.pm2.taskhunter.utility.JsonHelper;
import com.google.gson.JsonElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.math.BigDecimal;
import java.util.Map;

class GenericApiTest {

    private GenericApi api;
    private final String exampleModel = "{id: 1}";

    @Mock
    JsonHelper jsonHelper;

    @Mock
    FileIO fileIO;

    @BeforeEach
    void setUp() {
        api = new GenericApi(fileIO, jsonHelper,"");
        setupFileIO();
    }

    private void setupFileIO() {

    }

    @Test
    void testGetAll() {
        Map<BigDecimal, JsonElement> res = api.get();

    }

    @Test
    void testGet() {
        String res = api.get(BigDecimal.ONE);

    }

    @Test
    void testPost() {
        boolean res = api.post(exampleModel);
    }

    @Test
    void testPut() {
        boolean res = api.put(BigDecimal.ONE, exampleModel);
    }

    @Test
    void testDelete() {
        boolean res = api.delete(BigDecimal.ONE);
    }
}