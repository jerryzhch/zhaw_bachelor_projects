package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static ch.zhaw.pm3.checkmates.utils.NotationToPiece.createPieceFromNotation;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class NotationToPieceTest {

    Skill skill = new Skill(false, false, false, false);

    @Test
    void testCreateWhitePieces() {
        PlayerColor c = PlayerColor.WHITE;

        ChessPiece piece = createPieceFromNotation("pw", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.PAWN, c);


        piece = createPieceFromNotation("Ro", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Qo", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("Ho", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("hi", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("Kp", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("Bp", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.BISHOP, c);
    }

    @Test
    void testCreateBlackPieces() {
        PlayerColor c = PlayerColor.BLACK;

        ChessPiece piece = createPieceFromNotation("pb", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("PB", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("RB", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Rb", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Qb", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("QB", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("Hb", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("hb", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("Kn", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("Bo", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.BISHOP, c);
    }

    public void checkPiece(ChessPiece piece, PieceType type, PlayerColor color) {
        assertSame(color, piece.getPlayer());
        assertSame(type, piece.getType());
    }

}