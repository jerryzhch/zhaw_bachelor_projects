package ch.zhaw.pm3.checkmates.services;

import ch.zhaw.pm3.checkmates.enums.FieldColor;
import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.GameConfig;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessBoard;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessField;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ChessGameLogicTest {
    GameConfig config = new GameConfig();
    ChessBoard board = new ChessBoard();

    @Test
    public void testGetField() {
        ChessGameLogic game = new ChessGameLogic(config, board);
        ChessField field = game.getChessField(0, 0);

        assertSame(field.getFieldColor(), FieldColor.Beige);
        assertSame(field.getPiece().getType(), PieceType.ROOK);
        assertSame(field.getPiece().getPlayer(), PlayerColor.BLACK);
    }

    @Test
    public void testGetAlternateMoves() {
        ChessGameLogic game = new ChessGameLogic(config, board);
        ChessField field = game.getChessField(0, 6);

        List<ChessField> fields = game.getMovableFieldsAlternativeFirstMove(field);
        assertTrue(fields.contains(game.getChessField(0, 5)));
        assertTrue(fields.contains(game.getChessField(0, 4)));
    }

    @Test
    public void testGetMoves() {
        ChessGameLogic game = new ChessGameLogic(config, board);
        ChessField field = game.getChessField(0, 6);

        List<ChessField> fields = game.getMovableFields(field);
        assertTrue(fields.contains(game.getChessField(0, 5)));
    }

    @Test
    public void testGetAttacksNoTarget() {
        ChessGameLogic game = new ChessGameLogic(config, board);
        ChessField field = game.getChessField(0, 7);

        List<ChessField> fields = game.getAttackableFields(field);
        assertEquals(fields.size(), 0);
    }


    /*
    @Test
    public void testGetAttacks() {
        ChessBoard b1 = new ChessBoard();
        b1.getFields()[4][4].setPiece(new ChessPiece(PieceType.ROOK, PlayerColor.WHITE, new Skill(false, false, false, false)));

        ChessGameLogic game = new ChessGameLogic(config, b1);
        ChessField field = game.getChessField(4, 4);

        List<ChessField> fields = game.getAttackableFields(field);
        assertEquals(fields.size(), 1);
    }*/
}