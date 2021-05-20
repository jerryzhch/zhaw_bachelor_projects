package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class ChessFieldTest {
    private ChessField f;

    @BeforeEach
    void setUp() {
        f = new ChessField(FieldColor.BLACK, 1, 1);
        f.setPiece(new ChessPiece(PieceType.PAWN, PlayerColor.WHITE, mock(Skill.class)));
    }

    @Test
    void testGetPiece() {
        assertEquals(f.getPiece().getType(), PieceType.PAWN);
    }

    @Test
    void testSetPiece() {
        f.setPiece(new ChessPiece(PieceType.QUEEN, PlayerColor.WHITE, mock(Skill.class)));
        assertEquals(f.getPiece().getType(), PieceType.QUEEN);
    }

    @Test
    void testRemovePiece() {
        f.removePiece();
        assertNull(f.getPiece());
    }

    @Test
    void testHasPiece() {
        assertTrue(f.hasPiece());
    }

    @Test
    void testGetRow() {
        assertEquals(f.getRow(), 1);
    }

    @Test
    void testGetColumn() {
        assertEquals(f.getColumn(), 1);
    }

    @Test
    void testGetFieldColor() {
        assertEquals(f.getFieldColor(), FieldColor.BLACK);
    }

    @Test
    void testGetSVGPath() {
        assertNotNull(f.getSVGPath());
    }
}
