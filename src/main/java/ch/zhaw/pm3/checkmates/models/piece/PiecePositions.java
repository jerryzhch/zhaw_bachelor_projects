package ch.zhaw.pm3.checkmates.models.piece;

import ch.zhaw.pm3.checkmates.enums.PlayerColor;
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
        this.piecePositions = new String[8][4];
        if (color.equals("B")) { // black (top) pieces positions
            piecePositions[0] = new String[]{"P" + color, "R" + color};
            piecePositions[1] = new String[]{"P" + color, "H" + color};
            piecePositions[2] = new String[]{"P" + color, "B" + color};
            piecePositions[3] = new String[]{"P" + color, "Q" + color};
            piecePositions[4] = new String[]{"P" + color, "K" + color};
            piecePositions[5] = new String[]{"P" + color, "B" + color};
            piecePositions[6] = new String[]{"P" + color, "H" + color};
            piecePositions[7] = new String[]{"P" + color, "R" + color};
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


    /**
     * changes color
     * @param color PlayerColor for placement
     */
    public void setColor(PlayerColor color) {
        for (int i = 0; i < piecePositions.length; i++) {
            for (int j = 0; j < piecePositions[i].length; j++) {
                String piece = String.valueOf(getPiece(i, j).charAt(0)) + color.getColor().charAt(0);
                piecePositions[i][j] = piece;
            }
        }
    }


    /**
     * changes color
     * @param color PlayerColor for placement
     */
    public void setColor(String color) {
        for (int i = 0; i < piecePositions.length; i++) {
            for (int j = 0; j < piecePositions[i].length; j++) {
                String piece = getPiece(i, j).charAt(0) + color;
                piecePositions[i][j] = piece;
            }
        }
    }
}
