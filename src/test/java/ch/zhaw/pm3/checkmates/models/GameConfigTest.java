package ch.zhaw.pm3.checkmates.models;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class GameConfigTest {
    private GameConfig config;
    private final String gameConfigName = "Standard Chess Game";

    @BeforeAll
    void setup() {
        config = new GameConfig();
    }

    @Test
    void getPlayers() {
        assertEquals(config.getPlayers().size(), 2);
        assertEquals(config.getPlayers().get("White").getName(), "White");
        assertEquals(config.getPlayers().get("Black").getName(), "Black");
    }

    @Test
    void testSetConfigName() {
        config.setConfigName(gameConfigName);
    }

    @Test
    void getConfigName() {
        assertEquals(config.getConfigName(), gameConfigName);
    }
}
