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

        ChessPiece piece = createPieceFromNotation("p", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.PAWN, c);


        piece = createPieceFromNotation("R", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Q", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("H", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("h", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("K", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("B", skill, PlayerColor.WHITE);
        checkPiece(piece, PieceType.BISHOP, c);
    }

    @Test
    void testCreateBlackPieces() {
        PlayerColor c = PlayerColor.BLACK;

        ChessPiece piece = createPieceFromNotation("p", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("P", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.PAWN, c);

        piece = createPieceFromNotation("R", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.ROOK, c);

        piece = createPieceFromNotation("Q", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.QUEEN, c);

        piece = createPieceFromNotation("H", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("h", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KNIGHT, c);

        piece = createPieceFromNotation("K", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.KING, c);

        piece = createPieceFromNotation("B", skill, PlayerColor.BLACK);
        checkPiece(piece, PieceType.BISHOP, c);
    }

    public void checkPiece(ChessPiece piece, PieceType type, PlayerColor color) {
        assertSame(color, piece.getPlayer());
        assertSame(type, piece.getType());
    }

}