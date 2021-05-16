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
    private String[][] piecePositions;
    private transient PlayerColor playerColor = null;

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
     * (n for null)
     * n n n n n n n n
     * n n n n n n n n
     * P P P P P P P P
     * R H B Q K B H R
     */
    public PiecePositions() throws IllegalPieceColorException {
        this.piecePositions = new String[8][4];

        piecePositions[0] = new String[]{null, null, "P", "R"};
        piecePositions[1] = new String[]{null, null, "P", "H"};
        piecePositions[2] = new String[]{null, null, "P", "B"};
        piecePositions[3] = new String[]{null, null, "P", "Q"};
        piecePositions[4] = new String[]{null, null, "P", "K"};
        piecePositions[5] = new String[]{null, null, "P", "B"};
        piecePositions[6] = new String[]{null, null, "P", "H"};
        piecePositions[7] = new String[]{null, null, "P", "R"};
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

    public PlayerColor getColor() {
        return playerColor;
    }

    /**
     * changes color
     *
     * @param color PlayerColor for placement
     */
    public void setColor(PlayerColor color) {
        this.playerColor = color;
        for (int i = 0; i < piecePositions.length; i++) {
            for (int j = 0; j < piecePositions[i].length; j++) {
                String p = getPiece(i, j);
                if (p != null) {
                    String piece = String.valueOf(p.charAt(0)) + color.getColor().charAt(0);
                    piecePositions[i][j] = piece;
                }
            }
        }
    }

    /**
     * changes color
     *
     * @param color PlayerColor for placement
     */
    public void setColor(String color) {
        this.playerColor = PlayerColor.valueOf(color);
        for (int i = 0; i < piecePositions.length; i++) {
            for (int j = 0; j < piecePositions[i].length; j++) {
                String piece = getPiece(i, j).charAt(0) + color;
                piecePositions[i][j] = piece;
            }
        }
    }
}
