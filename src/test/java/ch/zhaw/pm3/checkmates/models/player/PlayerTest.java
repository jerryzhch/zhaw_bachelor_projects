package ch.zhaw.pm3.checkmates.models.player;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.exceptions.IllegalPieceColorException;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class PlayerTest {

    Player p;

    @BeforeEach
    void setUp() {
        try {
            p = new Player("Peter", new HashMap<>() {
                {
                    put(PieceType.PAWN, mock(PieceConfigModel.class));
                }
            }, new PiecePositions("W"));
        } catch (IllegalPieceColorException e) {
            e.printStackTrace();
        }
    }

    @Test
    void getName() {
        assertEquals(p.getName(), "Peter");
    }

    @Test
    void getPieceConfigs() {
        assertEquals(p.getPieceConfigs().size(), 1);
    }

    @Test
    void getPieceConfig() {
        assertNotNull(p.getPieceConfig(PieceType.PAWN));
    }
}