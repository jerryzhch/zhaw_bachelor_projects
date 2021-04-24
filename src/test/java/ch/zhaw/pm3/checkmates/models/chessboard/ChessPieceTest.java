package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChessPieceTest {

    ChessPiece p;

    @BeforeEach
    void setUp() {
        p = new ChessPiece(PieceType.PAWN, PlayerColor.WHITE, new Skill(true, true, true, true));
    }

    @Test
    void getType() {
        assertEquals(p.getType(), PieceType.PAWN);
    }

    @Test
    void getPlayer() {
        assertEquals(p.getPlayer(), PlayerColor.WHITE);
    }

    @Test
    void setHasMoved() {
        p.setHasMoved();
        assertTrue(p.hasMoved());
    }

    @Test
    void ignoresCollision() {
        assertTrue(p.ignoresCollision());
    }
}