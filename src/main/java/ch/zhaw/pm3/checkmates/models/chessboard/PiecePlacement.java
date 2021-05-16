package ch.zhaw.pm3.checkmates.models.chessboard;

import ch.zhaw.pm3.checkmates.exceptions.UnequalBoardsException;


/**
 * Model of PiecePlacement
 *
 * @author nitscman
 */
public class PiecePlacement {

    public String[][] placement = new String[8][8];

    /**
     * Default placement
     */
    public PiecePlacement() {
        placement[0][0] = "RB";
        placement[7][0] = "RB";

        placement[1][0] = "HB";
        placement[6][0] = "HB";

        placement[2][0] = "BB";
        placement[5][0] = "BB";

        placement[4][0] = "KB";
        placement[3][0] = "QB";

        placement[0][1] = "PB";
        placement[1][1] = "PB";
        placement[2][1] = "PB";
        placement[3][1] = "PB";
        placement[4][1] = "PB";
        placement[5][1] = "PB";
        placement[6][1] = "PB";
        placement[7][1] = "PB";

        //White Pieces
        placement[0][7] = "RW";
        placement[7][7] = "RW";

        placement[1][7] = "HW";
        placement[6][7] = "HW";

        placement[2][7] = "BW";
        placement[5][7] = "BW";

        placement[4][7] = "KW";
        placement[3][7] = "QW";


        placement[0][6] = "PW";
        placement[1][6] = "PW";
        placement[2][6] = "PW";
        placement[3][6] = "PW";
        placement[4][6] = "PW";
        placement[5][6] = "PW";
        placement[6][6] = "PW";
        placement[7][6] = "PW";
    }


    /**
     * Setup Placement
     *
     * @param placement of all Pieces
     */
    public PiecePlacement(String[][] placement) {
        this.placement = placement;
    }

    /**
     * Setup Placement with two 8 by 8 array and creates a single Placement
     *
     * @param playerTop player who's placements get flipped (Black)
     * @param playerBot player on Bot (White)
     */
    //ToDo the if condition is strange, since the if the first criteria is met the second criteria is never reached
    public PiecePlacement(String[][] playerTop, String[][] playerBot) throws UnequalBoardsException {
        if (playerBot.length == 0 || playerTop.length == 0 || !(playerBot.length == playerTop.length && playerBot[0].length == playerTop[0].length)) {
            throw new UnequalBoardsException();
        }
        String[][] placement = new String[8][8];

        String[][] playerTopFlipped = new String[playerTop.length][playerTop[0].length];
        for (int i = 0; i < playerTopFlipped.length; i++) {
            for (int j = 0; j < playerTop[i].length; j++) {
                playerTopFlipped[i][playerTop[i].length - 1 - j] = playerTop[i][j];
            }
        }

        for (int i = 0; i < placement.length; i++) {
            for (int j = 0; j < playerTopFlipped[i].length; j++) {
                String piece = playerTopFlipped[i][j];
                if (piece != null && piece.length() == 0) {
                    piece = playerTop[placement.length - i][placement.length - j];
                }
                placement[i][j] = piece;
            }
        }
        for (int i = 0; i < placement.length; i++) {
            for (int j = 0; j < playerBot[i].length; j++) {
                String piece = playerBot[i][j];
                if (piece != null && piece.length() == 0) {
                    piece = playerBot[i][j];
                }
                placement[i][j + 4] = piece;
            }
        }
        this.placement = placement;
    }

    /**
     * get value of field
     *
     * @param col column to get
     * @param row row to get
     * @return Shorthand for Piece
     */
    public String getPiece(int col, int row) {
        return placement[col][row];
    }
}
