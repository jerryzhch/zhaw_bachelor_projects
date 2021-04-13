package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.exceptions.IllegalPieceColorException;

/**
 * PiecePositions models the starting positions of the chess pieces.
 * Depending on the game situation, the default is used or a custom setting is provided.
 *
 * @author agboojer
 */
public class PiecePositions {
    private final String[][] piecePositions;

    /**
     * Custom chess piece starting position
     *
     * @param piecePositions custom piece starting piece positions
     */
    public PiecePositions(String[][] piecePositions) {
        this.piecePositions = piecePositions;
    }

    /**
     * Default chess piece starting positions
     * <p>
     * P P P P P P P P
     * R H B Q K B H R
     *
     * @param color either "B" for Black or "W" for white
     */
    public PiecePositions(String color) throws IllegalPieceColorException {
        this.piecePositions = new String[8][2];
        if (color.equals("B")) { // black (top) pieces positions
            piecePositions[0] = new String[]{"R" + color, "P" + color};
            piecePositions[1] = new String[]{"H" + color, "P" + color};
            piecePositions[2] = new String[]{"B" + color, "P" + color};
            piecePositions[3] = new String[]{"Q" + color, "P" + color};
            piecePositions[4] = new String[]{"K" + color, "P" + color};
            piecePositions[5] = new String[]{"B" + color, "P" + color};
            piecePositions[6] = new String[]{"H" + color, "P" + color};
            piecePositions[7] = new String[]{"R" + color, "P" + color};
        } else if (color.equals("W")) {// white (bottom) pieces positions
            piecePositions[0] = new String[]{"P" + color, "R" + color};
            piecePositions[1] = new String[]{"P" + color, "H" + color};
            piecePositions[2] = new String[]{"P" + color, "B" + color};
            piecePositions[3] = new String[]{"P" + color, "K" + color};
            piecePositions[4] = new String[]{"P" + color, "Q" + color};
            piecePositions[5] = new String[]{"P" + color, "B" + color};
            piecePositions[6] = new String[]{"P" + color, "H" + color};
            piecePositions[7] = new String[]{"P" + color, "R" + color};
        } else {
            throw new IllegalPieceColorException("Color Code was neither B nor W");
        }
    }

    public String[][] getPiecePositions() {
        return piecePositions;
    }


    /**
     * get value of field
     *
     * @param col column to get
     * @param row row to get
     * @return Shorthand for Piece
     */
    public String getPiece(int col, int row) {
        return piecePositions[col][row];
    }
}
