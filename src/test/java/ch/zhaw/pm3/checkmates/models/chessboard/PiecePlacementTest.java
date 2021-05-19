package ch.zhaw.pm3.checkmates.models.chessboard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PiecePlacementTest {
    private PiecePlacement piecePlacement;

    @BeforeEach
    void setUp() {
        piecePlacement = new PiecePlacement();
    }

    @Test
    void testGetPiece() {
        assertEquals("r", piecePlacement.getPiece(0, 0).toLowerCase(Locale.ROOT));
    }
}
