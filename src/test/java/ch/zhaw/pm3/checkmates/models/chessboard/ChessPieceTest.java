package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChessPieceTest {
    private ChessPiece p;
    private final Skill skills = new Skill(true, false, true, false);

    @BeforeEach
    void setUp() {
        p = new ChessPiece(PieceType.PAWN, PlayerColor.WHITE, new Skill(true, true, true, true));
    }

    @Test
    void testSetAndType() {
        p.setType(PieceType.BISHOP);
        assertEquals(p.getType(), PieceType.BISHOP);
    }

    @Test
    void testSetAndGetSkills() {
        p.setSkills(skills);
        assertEquals(p.getSkills(), skills);
    }

    @Test
    void testGetPlayer() {
        assertEquals(p.getPlayer(), PlayerColor.WHITE);
    }

    @Test
    void testSetHasMoved() {
        p.setHasMoved();
        assertTrue(p.hasMoved());
    }

    @Test
    void testIgnoresCollision() {
        assertTrue(p.ignoresCollision());
    }
}
