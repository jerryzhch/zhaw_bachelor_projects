package ch.zhaw.pm3.checkmates.models.player;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.PieceConfigModel;
import ch.zhaw.pm3.checkmates.models.piece.PiecePositions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class PlayerTest {
    private Player p;
    private final PlayerColor pc = PlayerColor.BLACK;
    private final String name = "Peter";
    private final Map<PieceType, PieceConfigModel> pConfigs = new HashMap<>() {
        {
            put(PieceType.PAWN, mock(PieceConfigModel.class));
            put(PieceType.QUEEN, mock(PieceConfigModel.class));
            put(PieceType.KING, mock(PieceConfigModel.class));
            put(PieceType.ROOK, mock(PieceConfigModel.class));
            put(PieceType.KNIGHT, mock(PieceConfigModel.class));
        }
    };

    @BeforeEach
    void setUp() {
        p = new Player("White", new HashMap<>() {
            {
                put(PieceType.PAWN, mock(PieceConfigModel.class));
            }
        }, new PiecePositions());
    }

    @Test
    void testGetPieceConfig() {
        assertNotNull(p.getPieceConfig(PieceType.PAWN));
    }

    @Test
    void testSetAndGetPlayerColor() {
        p.setPlayerColor(pc);
        assertEquals(pc, p.getColorFromStartingPosition());
    }

    @Test
    void testGetAndSetName() {
        p.setName(name);
        assertEquals(name, p.getName());
    }

    @Test
    void testSetAndGetPieceConfigs() {
        p.setPieceConfigs(pConfigs);
        assertEquals(pConfigs, p.getPieceConfigs());
    }
}
