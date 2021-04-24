package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static ch.zhaw.pm3.checkmates.utils.NotationToPiece.*;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class NotationToPieceTest {

    Skill skill = new Skill(false, false, false, false);

    @Test
    void testCreateWhitePieces() {
        PlayerColor c = PlayerColor.WHITE;

        ChessPiece piece = createPieceFromNotation("pw", skill);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("PW", skill);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("RW", skill);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("RW", skill);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Qw", skill);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("QW", skill);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("HW", skill);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("hw", skill);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("KW", skill);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("BW", skill);
        checkPiece(piece, PieceType.BISHOP, c);
    }

    @Test
    void testCreateBlackPieces() {
        PlayerColor c = PlayerColor.BLACK;

        ChessPiece piece = createPieceFromNotation("pb", skill);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("PB", skill);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("RB", skill);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Rb", skill);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Qb", skill);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("QB", skill);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("Hb", skill);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("hb", skill);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("Kb", skill);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("Bb", skill);
        checkPiece(piece, PieceType.BISHOP, c);
    }


    @Test
    void testCreateRedPiece() {
        assertThrows(IllegalStateException.class, () -> createPieceFromNotation("PR", skill));
    }

    @Test
    void testCreateBadPiece() {
        assertThrows(IllegalStateException.class, () -> createPieceFromNotation("ÜW", skill));
    }


    public void checkPiece(ChessPiece piece, PieceType type, PlayerColor color) {
        assertSame(color, piece.getPlayer());
        assertSame(type, piece.getType());
    }

}