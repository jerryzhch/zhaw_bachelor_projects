package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.models.chessboard.ChessPiece;
import ch.zhaw.pm3.checkmates.models.piece.properties.Skill;

import java.util.Locale;

/**
 * NotationToPiece creates a ChessPiece
 *
 * @author agboojer
 */
public class NotationToPiece {

    /**
     * Turns Notation into a piece (ex PW = Pawn White or QB = Queen Black)
     * Beware Knight uses H as in Horse
     *
     * @param notation    String visualisation of Piece
     * @param skills      skills of piece
     * @param playerColor Color of piece
     * @return ChessPieceModel by notation
     */
    public static ChessPiece createPieceFromNotation(String notation, Skill skills, PlayerColor playerColor) throws IllegalStateException {
        PieceType pieceType;
        notation = notation.toLowerCase(Locale.ROOT);
        if (notation.length() != 1) throw new IllegalStateException("Notation has wrong length");

        switch (notation.charAt(0)) {
            case 'p':
                pieceType = PieceType.PAWN;
                break;
            case 'k':
                pieceType = PieceType.KING;
                break;
            case 'q':
                pieceType = PieceType.QUEEN;
                break;
            case 'r':
                pieceType = PieceType.ROOK;
                break;
            case 'b':
                pieceType = PieceType.BISHOP;
                break;
            case 'h':
                pieceType = PieceType.KNIGHT;
                break;
            default:
                throw new IllegalStateException("Unexpected value for PieceType: " + notation);
        }
        return new ChessPiece(pieceType, playerColor, skills);
    }
}
