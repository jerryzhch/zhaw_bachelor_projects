package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.exceptions.ServiceNotInitialized;
import ch.zhaw.pm3.checkmates.mvc.models.GameConfigModel;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

class ConfigFileServiceTest {


    @Test
    @Order(1)
    void testNotInitialized() {
        assertThrows(ServiceNotInitialized.class, () -> {
            ConfigFileService.deleteGameConfig(anyString());
            ConfigFileService.getGameConfig(anyString());
            ConfigFileService.getGameConfigs();
            ConfigFileService.saveGameConfig(anyString(), any(GameConfigModel.class));
        });
    }
    // TODO: more tests
}
