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

    ChessField f;

    @BeforeEach
    void setUp() {
        f = new ChessField(FieldColor.Brown, 1, 1);
        f.setPiece(new ChessPiece(PieceType.PAWN, PlayerColor.WHITE, mock(Skill.class)));
    }

    @Test
    void getPiece() {
        assertEquals(f.getPiece().getType(), PieceType.PAWN);
    }

    @Test
    void setPiece() {
        f.setPiece(new ChessPiece(PieceType.QUEEN, PlayerColor.WHITE, mock(Skill.class)));
        assertEquals(f.getPiece().getType(), PieceType.QUEEN);
    }

    @Test
    void removePiece() {
        f.removePiece();
        assertNull(f.getPiece());

    }

    @Test
    void hasPiece() {
        assertTrue(f.hasPiece());
    }

    @Test
    void getRow() {
        assertEquals(f.getRow(), 1);
    }

    @Test
    void getColumn() {
        assertEquals(f.getColumn(), 1);
    }

    @Test
    void getFieldColor() {

        assertEquals(f.getFieldColor(), FieldColor.Brown);
    }

    @Test
    void getSVGPath() {
        assertNotNull(f.getSVGPath());
    }
}