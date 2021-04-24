package ch.zhaw.pm3.checkmates.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameConfigTest {
    GameConfig config = new GameConfig();

    @Test
    void getPlayers() {
        assertEquals(config.getPlayers().size(), 2);
        assertEquals(config.getPlayers().get("White").getName(), "White");
        assertEquals(config.getPlayers().get("Black").getName(), "Black");
    }

    @Test
    void getConfigName() {
        assertEquals(config.getConfigName(), "Standard Chess Game");
    }
}