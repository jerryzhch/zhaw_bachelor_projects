package ch.zhaw.pm3.checkmates.utils;

import ch.zhaw.pm3.checkmates.enums.PieceType;
import ch.zhaw.pm3.checkmates.enums.PlayerColor;
import ch.zhaw.pm3.checkmates.mvc.models.chessboard.ChessPieceModel;

import java.util.Locale;

public class NotationToPiece {

    /**
     * Turns Notation into a piece (ex PW = Pawn White or QB = Queen Black)
     * Beware Knight uses H as in Horse
     *
     * @param notation String visualisation of Piece
     * @return Chesspiece of Type and Color given by notation
     */
    public static ChessPieceModel createPieceFromNotation(String notation) throws IllegalStateException {
        PlayerColor c;
        PieceType t;
        notation = notation.toLowerCase(Locale.ROOT);
        if (notation.length() != 2) throw new IllegalStateException("Notation has wrong length");

        switch (notation.charAt(0)) {
            case 'p':
                t = PieceType.PAWN;
                break;
            case 'k':
                t = PieceType.KING;
                break;
            case 'q':
                t = PieceType.QUEEN;
                break;
            case 'r':
                t = PieceType.ROOK;
                break;
            case 'b':
                t = PieceType.BISHOP;
                break;
            case 'h':
                t = PieceType.KNIGHT;
                break;
            default:
                throw new IllegalStateException("Unexpected value for PieceType: " + notation.charAt(0));
        }


        switch (notation.charAt(1)) {
            case 'w':
                c = PlayerColor.WHITE;
                break;
            case 'b':
                c = PlayerColor.BLACK;
                break;
            default:
                throw new IllegalStateException("Unexpected value for Color: " + notation.charAt(1));

        }
        return new ChessPieceModel(t, c);
    }
}
