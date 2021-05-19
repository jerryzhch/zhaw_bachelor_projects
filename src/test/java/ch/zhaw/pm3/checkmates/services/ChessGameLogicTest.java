package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ChessGameLogicTest {
    private final GameConfig config = new GameConfig();
    private final ChessBoard board = new ChessBoard();
    private ChessField field;
    private ChessGameLogic game;

    @BeforeAll
    void setup() {
        game = new ChessGameLogic(config, board);
        field = game.getChessField(0, 6);
    }

    @Test
    void testGetField() {
        ChessField field = game.getChessField(0, 0);

        assertSame(field.getFieldColor(), FieldColor.WHITE);
        assertSame(field.getPiece().getType(), PieceType.ROOK);
        assertSame(field.getPiece().getPlayer(), PlayerColor.BLACK);
    }

    @Test
    void testGetAlternateMoves() {
        ChessField field = game.getChessField(0, 6);

        List<ChessField> fields = game.getMovableFieldsAlternativeFirstMove(field);
        assertTrue(fields.contains(game.getChessField(0, 5)));
        assertTrue(fields.contains(game.getChessField(0, 4)));
    }

    @Test
    void testGetMoves() {
        List<ChessField> fields = game.getMovableFields(field);
        assertTrue(fields.contains(game.getChessField(0, 5)));
    }

    @Test
    void testGetAttacksNoTarget() {
        ChessField field = game.getChessField(0, 7);

        List<ChessField> fields = game.getAttackableFields(field);
        assertEquals(fields.size(), 0);
    }

    @Test
    void testGetPlayersfromGameConfig() {
        assertEquals(game.getPlayersfromGameConfig().size(), 2);
    }

    @Test
    void testGetChessFields() {
        assertEquals(game.getChessFields().length, game.getChessFields()[1].length);
    }

    @Test
    void testMovePiece() {
        ChessPiece piece = game.movePiece(game.getChessFields()[2][2]);
        if (game.getSelectedField() != null)
            assertTrue(piece == null || piece.equals(game.getSelectedField().getPiece()));
    }

    @Test
    void testGetSelectedField() {
        assertTrue((game.getSelectedField() == null || game.getSelectedField().equals(field)));
    }

    @Test
    void testGetChessFieldOutside() {
        assertNull(game.getChessField(10, 103));
    }

    @Test
    void testCheckIfPromote() {
        ChessField field = game.getChessField(1, 0);
        assertFalse(game.checkIfPromote(field, game.getChessFields()[1][0].getPiece()));
        assertTrue(game.checkIfPromote(field, game.getChessFields()[1][7].getPiece()));
    }
}
